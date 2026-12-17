package com.itmecasey.arcarmor.dev;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.ArmorNames;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorSystem;
import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.Augments;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.arcdriller.item.ArcTool;
import com.itmecasey.arcdriller.menu.AssemblyTableMenu;
import com.itmecasey.barelycore.api.compat.BarelyCoreMods;
import com.itmecasey.barelycore.api.event.BarelyCoreEvents;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Headless server check, run once at server start. Ends with {@code SELFTEST DONE failures=N} and stops the server. */
public final class SelfTest {
    private static final Logger LOGGER = LoggerFactory.getLogger("ArcArmor");
    private static int failures;

    private SelfTest() {
    }

    public static void install() {
        // mobs are only found in chunks that are ticking, so the chunk is forced and the checks wait for it
        BarelyCoreEvents.serverStarted(server -> {
            BlockPos at = server.overworld().getRespawnData().pos();
            server.overworld().setChunkForced(at.getX() >> 4, at.getZ() >> 4, true);
        });
        int[] ticks = {0};
        BarelyCoreEvents.serverTick(server -> {
            // as soon as mobs can be found: a game test server stops by itself once its own test is over
            if (ticks[0] < 0) {
                return;
            }
            if (++ticks[0] < 40 && !server.overworld().isPositionEntityTicking(server.overworld().getRespawnData().pos())) {
                // chunks load on other threads and these ticks are unthrottled, so give them real time
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return;
            }
            ticks[0] = Integer.MIN_VALUE;
            try {
                run(server);
            } catch (RuntimeException ex) {
                LOGGER.error("self test crashed", ex);
                check("no_crash", false);
            }
            LOGGER.info("SELFTEST DONE failures={}", failures);
            server.halt(false);
        });
    }

    private static void check(String name, boolean ok) {
        if (!ok) {
            failures++;
        }
        LOGGER.info("SELFTEST {} {}", ok ? "PASS" : "FAIL", name);
    }

    /** A player that is never added to the world; its connection just collects packets. */
    private static ServerPlayer fakePlayer(ServerLevel level) {
        var profile = new com.mojang.authlib.GameProfile(java.util.UUID.nameUUIDFromBytes("arcarmor-selftest".getBytes()), "ArcArmorTest");
        ServerPlayer fake = new ServerPlayer(level.getServer(), level, profile, net.minecraft.server.level.ClientInformation.createDefault());
        fake.connection = new net.minecraft.server.network.ServerGamePacketListenerImpl(level.getServer(),
                new net.minecraft.network.Connection(net.minecraft.network.protocol.PacketFlow.SERVERBOUND), fake,
                net.minecraft.server.network.CommonListenerCookie.createInitial(profile, false));
        fake.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        return fake;
    }

    private static ItemStack piece(String name, int energy, Map<String, Integer> chips) {
        ItemStack stack = new ItemStack(ModContent.item(name));
        ((ArcTool) stack.getItem()).applyAugments(stack, chips, null);
        ArcDrillItem.setEnergy(stack, energy);
        return stack;
    }

    private static void wear(ServerPlayer player, String tier, int energy, Map<String, Integer> chestChips) {
        for (ArmorPiece piece : ArmorPiece.values()) {
            String name = tier + "_" + piece.name().toLowerCase(java.util.Locale.ROOT);
            player.setItemSlot(ArcArmorItem.slot(piece), piece(name, energy, piece == ArmorPiece.CHESTPLATE ? chestChips : Map.of()));
        }
    }

    private static void give(ServerPlayer player, int slot, String id, int count) {
        player.getInventory().setItem(slot, new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(id)), count));
    }

    private static int energy(ServerPlayer player, ArmorPiece piece) {
        return ArcDrillItem.energy(Worn.stack(player, piece));
    }

    private static void fit(ServerPlayer player, ArmorPiece piece, Map<String, Integer> chips) {
        String name = "singularity_" + piece.name().toLowerCase(java.util.Locale.ROOT);
        player.setItemSlot(ArcArmorItem.slot(piece), piece(name, 5_000_000, chips));
    }

    private static double modifier(ServerPlayer player, net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute> attribute, String chip) {
        var modifier = player.getAttribute(attribute).getModifier(ModContent.id("chip/" + chip));
        return modifier == null ? 0 : modifier.amount();
    }

    private static boolean is(double actual, double wanted) {
        return Math.abs(actual - wanted) < 1e-6;
    }

    /** The helmet, leggings and boots chips, each through the real server tick. */
    private static void chips(ServerPlayer player, ServerLevel level, BlockPos base) {
        player.getInventory().clearContent();
        player.removeAllEffects();
        fit(player, ArmorPiece.HELMET, Map.of("respiration", 3, "aqua_affinity", 1, "night_vision", 1));
        fit(player, ArmorPiece.LEGGINGS, Map.of("swift_sneak", 3, "speed", 2, "step_assist", 1));
        fit(player, ArmorPiece.BOOTS, Map.of("feather_falling", 4, "depth_strider", 3, "jump", 2));
        player.tickCount = 20;
        ArmorSystem.tick(player);
        var attr = net.minecraft.world.entity.ai.attributes.Attributes.OXYGEN_BONUS;
        check("respiration_chip", is(modifier(player, attr, "respiration"), 3));
        check("aqua_affinity_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.SUBMERGED_MINING_SPEED, "aqua_affinity"), 0.8));
        check("night_vision_chip", player.hasEffect(net.minecraft.world.effect.MobEffects.NIGHT_VISION));
        check("swift_sneak_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.SNEAKING_SPEED, "swift_sneak"), 0.14 * 3));
        check("speed_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, "speed"), 0.20));
        check("step_assist_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT, "step_assist"), 0.5));
        check("feather_falling_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.FALL_DAMAGE_MULTIPLIER, "feather_falling"), -0.6));
        check("depth_strider_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.WATER_MOVEMENT_EFFICIENCY, "depth_strider"), 1));
        check("jump_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.JUMP_STRENGTH, "jump"), 0.12));

        fit(player, ArmorPiece.BOOTS, Map.of("soul_speed", 2));
        BlockPos under = base.below();
        var was = level.getBlockState(under);
        level.setBlockAndUpdate(under, net.minecraft.world.level.block.Blocks.SOUL_SOIL.defaultBlockState());
        ArmorSystem.tick(player);
        check("soul_speed_chip", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, "soul_speed"), 0.85));
        level.setBlockAndUpdate(under, net.minecraft.world.level.block.Blocks.STONE.defaultBlockState());
        ArmorSystem.tick(player);
        check("soul_speed_ends_off_soul_blocks", is(modifier(player, net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, "soul_speed"), 0));

        fit(player, ArmorPiece.BOOTS, Map.of("frost_walker", 2));
        BlockPos water = under.offset(2, 0, 0);
        level.setBlockAndUpdate(water.below(), net.minecraft.world.level.block.Blocks.STONE.defaultBlockState());
        level.setBlockAndUpdate(water.above(), net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(water, net.minecraft.world.level.block.Blocks.WATER.defaultBlockState());
        player.setOnGround(true);
        ArmorSystem.tick(player);
        check("frost_walker_chip", level.getBlockState(water).is(net.minecraft.world.level.block.Blocks.FROSTED_ICE));
        level.setBlockAndUpdate(water, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(water.below(), net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(under, was);

        fit(player, ArmorPiece.LEGGINGS, Map.of("magnet", 3));
        var drop = new net.minecraft.world.entity.item.ItemEntity(level, player.getX() + 4, player.getY(), player.getZ(),
                new ItemStack(net.minecraft.world.item.Items.DIAMOND));
        drop.setNoPickUpDelay();
        level.addFreshEntity(drop);
        int before = energy(player, ArmorPiece.LEGGINGS);
        ArmorSystem.magnet(player);
        check("magnet_chip_pulls", drop.distanceToSqr(player) < 1);
        check("magnet_chip_costs_fe", before - energy(player, ArmorPiece.LEGGINGS) == 50);
        drop.setPos(player.getX() + 4, player.getY(), player.getZ());
        Worn.stack(player, ArmorPiece.LEGGINGS).set(ModContent.SETTINGS, Map.of("magnet_range", 2));
        ArmorSystem.magnet(player);
        check("magnet_range_setting_limits_the_pull", drop.distanceToSqr(player) > 9);
        drop.discard();

        for (ArmorPiece piece : ArmorPiece.values()) {
            player.setItemSlot(ArcArmorItem.slot(piece), ItemStack.EMPTY);
        }
        ArmorSystem.tick(player);
        check("chips_end_when_armor_comes_off", is(modifier(player, attr, "respiration"), 0));
    }

    private static void run(MinecraftServer server) {
        check("mod_loaded", BarelyCoreMods.isLoaded(ArcArmor.MODID));
        check("arcdriller_loaded", BarelyCoreMods.isLoaded("arcdriller"));
        ServerLevel level = server.overworld();
        BlockPos base = level.getRespawnData().pos().atY(200);
        level.getChunk(base);
        ServerPlayer player = fakePlayer(level);
        // the middle of a chunk, so the mobs spawned a few blocks away are in a loaded one
        base = new BlockPos((base.getX() >> 4 << 4) + 7, 200, (base.getZ() >> 4 << 4) + 7);
        player.setPos(base.getX() + 0.5, base.getY(), base.getZ() + 0.5);

        boolean items = true;
        for (String name : ArmorNames.items()) {
            items &= BuiltInRegistries.ITEM.containsKey(ModContent.id(name));
        }
        check("all_items_registered", items);

        boolean chips = true;
        for (ArmorTier tier : ArmorTier.values()) {
            for (ArmorPiece piece : ArmorPiece.values()) {
                for (String augment : ArmorNames.slots(tier, piece)) {
                    chips &= Augments.chip(augment) != null;
                }
            }
        }
        check("every_slot_has_a_chip_item", chips);

        int assembly = 0;
        for (var holder : server.getRecipeManager().getRecipes()) {
            Identifier id = holder.id().identifier();
            if (id.getNamespace().equals("arcarmor")) {
                if (id.getPath().startsWith("assembly/")) {
                    assembly++;
                }
            }
        }
        check("assembly_recipes_load", assembly == 9 + 16 + ArmorNames.OWN_CHIPS.size());

        // building the next tier uses up the piece below it, and the chips that were on it drop out
        player.getInventory().clearContent();
        player.getInventory().setItem(0, piece("spark_helmet", 100_000, Map.of("protection", 2, "respiration", 1)));
        give(player, 1, "arcarmor:arc_plating", 2);
        give(player, 2, "arcdriller:capacitor_bank_cell", 2);
        give(player, 3, "arcdriller:control_board", 1);
        give(player, 4, "arcarmor:servo_joint", 2);
        check("arc_helmet_is_assembled", AssemblyTableMenu.build(player, ModContent.id("assembly/arc_helmet")));
        ItemStack made = ItemStack.EMPTY;
        boolean sparkLeft = false;
        for (ItemStack stack : player.getInventory().getNonEquipmentItems()) {
            if (stack.is(ModContent.item("arc_helmet"))) {
                made = stack;
            }
            sparkLeft |= stack.is(ModContent.item("spark_helmet"));
        }
        check("spark_helmet_is_used_up", !made.isEmpty() && !sparkLeft);
        check("new_tier_starts_without_chips", !made.isEmpty() && ((ArcTool) made.getItem()).fittedAugments(made).isEmpty());
        int protection = 0, respiration = 0;
        for (var drop : level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, player.getBoundingBox().inflate(6))) {
            if (drop.getItem().is(Augments.chip("protection"))) {
                protection += drop.getItem().getCount();
            } else if (drop.getItem().is(Augments.chip("respiration"))) {
                respiration += drop.getItem().getCount();
            }
            drop.discard();
        }
        check("its_chips_drop_out", protection == 2 && respiration == 1);
        player.getInventory().clearContent();

        // the Assembly Table takes armor in its bay and writes chips to it
        AssemblyTableMenu menu = new AssemblyTableMenu(1, player.getInventory(),
                ContainerLevelAccess.create(level, base));
        menu.showUpgrades(true);
        ItemStack bay = new ItemStack(ModContent.item("spark_chestplate"));
        check("table_accepts_armor", menu.slots.get(AssemblyTableMenu.DRILL_SLOT).mayPlace(bay));
        menu.slots.get(AssemblyTableMenu.DRILL_SLOT).set(bay);
        int slot = AssemblyTableMenu.FIRST_CHIP;
        check("table_accepts_protection_chip", menu.slots.get(slot).mayPlace(new ItemStack(Augments.chip("protection"))));
        menu.slots.get(slot).set(new ItemStack(Augments.chip("protection"), 2));
        check("table_fits_the_chip", ((ArcTool) bay.getItem()).fittedAugments(bay).getOrDefault("protection", 0) == 2);

        // capacity and tier caps
        ItemStack capped = piece("spark_boots", 0, Map.of("capacity", 5));
        check("chip_level_capped_by_tier", ArcDrillItem.capacity(capped) == 500_000);

        // the shield
        wear(player, "singularity", 5_000_000, Map.of());
        float left = ArmorSystem.damage(player, level.damageSources().generic(), 10.0F);
        check("full_singularity_absorbs_90", Math.abs(left - 1.0F) < 0.01F);
        int spent = 0;
        for (ArmorPiece p : ArmorPiece.values()) {
            spent += 5_000_000 - energy(player, p);
        }
        check("nine_points_cost_9000_fe", Math.abs(spent - 9_000) < 10);
        check("drowning_goes_through", ArmorSystem.damage(player, level.damageSources().drown(), 4.0F) == 4.0F);
        check("kill_goes_through", ArmorSystem.damage(player, level.damageSources().genericKill(), 4.0F) == 4.0F);
        wear(player, "spark", 25_000, Map.of());
        check("reserve_is_kept", ArmorSystem.damage(player, level.damageSources().generic(), 10.0F) == 10.0F);
        wear(player, "spark", 250_000, Map.of());
        check("full_spark_absorbs_40", Math.abs(ArmorSystem.damage(player, level.damageSources().generic(), 10.0F) - 6.0F) < 0.01F);

        // unpowered armor is weak
        ItemStack dead = piece("storm_chestplate", 0, Map.of());
        ArmorSystem.refreshAttributes(dead);
        check("unpowered_is_leather_grade", dead.get(DataComponents.ATTRIBUTE_MODIFIERS)
                .equals(ArcArmorItem.attributes(ArmorTier.STORM, ArmorPiece.CHESTPLATE, false)));
        ArcDrillItem.setEnergy(dead, 1_000);
        ArmorSystem.refreshAttributes(dead);
        check("power_brings_the_armor_back", dead.get(DataComponents.ATTRIBUTE_MODIFIERS)
                .equals(ArcArmorItem.attributes(ArmorTier.STORM, ArmorPiece.CHESTPLATE, true)));

        // pooled energy
        wear(player, "arc", 0, Map.of());
        ArcDrillItem.setEnergy(Worn.stack(player, ArmorPiece.CHESTPLATE), 400_000);
        ArmorSystem.pool(player);
        check("full_set_pools", energy(player, ArmorPiece.HELMET) == 100_000 && energy(player, ArmorPiece.BOOTS) == 100_000);

        // lightning
        wear(player, "storm", 2_000_000, Map.of());
        check("storm_set_is_lightning_proof", ArmorSystem.damage(player, level.damageSources().lightningBolt(), 5.0F) == 0.0F);
        wear(player, "arc", 750_000, Map.of());
        check("arc_set_is_not", ArmorSystem.damage(player, level.damageSources().lightningBolt(), 5.0F) > 0.0F);

        // pushback
        Zombie zombie = net.minecraft.world.entity.EntityType.ZOMBIE.create(level, EntitySpawnReason.COMMAND);
        zombie.setPos(player.getX() + 2, player.getY(), player.getZ());
        zombie.setNoAi(true);
        level.addFreshEntity(zombie);
        wear(player, "storm", 2_000_000, Map.of("pushback", 3));
        int cooldown = ArmorSystem.pushback(player);
        check("pushback_fires", cooldown == 80);
        check("pushback_throws_away", zombie.getDeltaMovement().x > 0.5);
        wear(player, "arc", 750_000, Map.of("pushback", 3));
        check("pushback_needs_storm", ArmorSystem.pushback(player) == 0);
        zombie.discard();

        // thorns
        Zombie attacker = net.minecraft.world.entity.EntityType.ZOMBIE.create(level, EntitySpawnReason.COMMAND);
        attacker.setPos(player.getX() + 3, player.getY(), player.getZ());
        level.addFreshEntity(attacker);
        float before = attacker.getHealth();
        wear(player, "arc", 750_000, Map.of("thorns", 3));
        ArmorSystem.damage(player, level.damageSources().mobAttack(attacker), 4.0F);
        check("thorns_hurts_the_attacker", attacker.getHealth() < before);
        attacker.discard();

        // flight
        wear(player, "singularity", 5_000_000, Map.of("flight", 3));
        ArmorSystem.flight(player);
        check("flight_granted", player.getAbilities().mayfly);
        player.getAbilities().flying = true;
        ArcDrillItem.setEnergy(Worn.stack(player, ArmorPiece.CHESTPLATE), 100);
        ArmorSystem.flight(player);
        check("flight_stops_at_low_power", !player.getAbilities().mayfly && !player.getAbilities().flying);
        wear(player, "storm", 2_000_000, Map.of("flight", 3));
        ArmorSystem.flight(player);
        check("flight_needs_singularity", !player.getAbilities().mayfly);

        // Last Stand
        wear(player, "storm", 2_000_000, Map.of("last_stand", 1));
        player.setHealth(1.0F);
        check("last_stand_saves", ArmorSystem.lastStand(player, level.damageSources().generic()) && player.getHealth() == 8.0F);
        check("last_stand_has_a_cooldown", !ArmorSystem.lastStand(player, level.damageSources().generic()));

        // the effects clients are told to draw
        java.util.List<Integer> effects = new java.util.ArrayList<>();
        com.itmecasey.arcarmor.net.EffectPayload.observer = payload -> effects.add(payload.kind());
        wear(player, "singularity", 5_000_000, Map.of());
        ArmorSystem.damage(player, level.damageSources().generic(), 4.0F);
        check("a_hit_flashes_the_shield", effects.equals(java.util.List.of(0)));
        effects.clear();
        wear(player, "spark", 27_000, Map.of());
        ArmorSystem.damage(player, level.damageSources().generic(), 100.0F);
        check("running_dry_breaks_the_shield", effects.equals(java.util.List.of(1)));
        effects.clear();
        ArmorSystem.damage(player, level.damageSources().generic(), 4.0F);
        check("an_empty_shield_shows_nothing", effects.isEmpty());
        Zombie near = net.minecraft.world.entity.EntityType.ZOMBIE.create(level, EntitySpawnReason.COMMAND);
        near.setPos(player.getX() + 2, player.getY(), player.getZ());
        near.setNoAi(true);
        level.addFreshEntity(near);
        wear(player, "storm", 2_000_000, Map.of("pushback", 3));
        ArmorSystem.pushback(player);
        check("pushback_draws_its_ring", effects.equals(java.util.List.of(2)));
        near.discard();
        effects.clear();
        wear(player, "singularity", 5_000_000, Map.of());
        for (int i = 0; i < 4; i++) {
            ArmorSystem.damage(player, level.damageSources().inFire(), 1.0F);
        }
        check("fire_shows_the_shield_once", java.util.Collections.frequency(effects, 0) == 1);
        check("every_fire_hit_steadies_the_camera", java.util.Collections.frequency(effects, 4) == 4);
        effects.clear();
        var arrow = net.minecraft.world.entity.EntityType.ARROW.create(level, EntitySpawnReason.COMMAND);
        arrow.setPos(player.getX() + 2.5, player.getEyeY(), player.getZ());
        arrow.setDeltaMovement(-1.5, 0, 0);
        level.addFreshEntity(arrow);
        wear(player, "singularity", 5_000_000, Map.of("pushback", 5));
        ArmorSystem.pushback(player);
        check("a_deflected_arrow_shows_the_shield_not_the_ring", effects.equals(java.util.List.of(0)));
        arrow.discard();
        effects.clear();
        wear(player, "singularity", 5_000_000, Map.of("flight", 3));
        player.getAbilities().flying = true;
        player.tickCount = 5;
        ArmorSystem.flight(player);
        check("flying_lights_the_thrusters", effects.equals(java.util.List.of(3)));
        player.getAbilities().flying = false;
        com.itmecasey.arcarmor.net.EffectPayload.observer = payload -> { };

        // the script reads see what is worn
        wear(player, "arc", 750_000, Map.of("thorns", 2));
        check("script_reads_worn_armor", com.itmecasey.arcarmor.ScriptReads.of(player).size() == 4);

        chips(player, level, base);

        boolean sounds = true;
        for (String name : java.util.List.of("shield_hit", "shield_break", "pushback", "flight_start", "flight_loop", "flight_stop", "low_power", "last_stand", "equip_spark", "equip_arc", "equip_storm", "equip_singularity", "thorns_zap")) {
            sounds &= BuiltInRegistries.SOUND_EVENT.containsKey(ModContent.id(name));
        }
        check("sounds_registered", sounds);

        check("config_values_exist", com.itmecasey.barelycore.api.config.BarelyCoreConfigs.entries(ArcArmor.MODID).size() == 17);
        for (var entry : com.itmecasey.barelycore.api.config.BarelyCoreConfigs.entries(ArcArmor.MODID)) {
            LOGGER.info("SELFTEST config {} = {}", entry.name(), entry.value());
        }

        // charging from a battery pack
        player.getInventory().clearContent();
        wear(player, "arc", 0, Map.of());
        ItemStack battery = new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("arcdriller", "battery_pack")));
        ArcDrillItem.setEnergy(battery, 5_000_000);
        player.getInventory().setItem(0, battery);
        ArmorSystem.tick(player);
        check("battery_tops_up_armor", energy(player, ArmorPiece.HELMET) > 0);
    }
}
