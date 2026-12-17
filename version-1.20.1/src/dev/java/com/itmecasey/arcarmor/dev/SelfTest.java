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
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Headless server check, run once on the game test server. Ends with {@code SELFTEST DONE failures=N}; the loader's game test
 * waits for that and then lets the server stop.
 */
public final class SelfTest {
    private static final Logger LOGGER = LoggerFactory.getLogger("ArcArmor");
    private static int failures;

    private SelfTest() {
    }

    private static volatile int result = -1;

    /** The number of failed checks, or -1 while the checks have not finished. */
    public static int failures() {
        return result;
    }

    public static void install() {
        // mobs are only found in chunks that are ticking, so the chunk is forced and the checks wait for it
        BarelyCoreEvents.serverStarted(server -> {
            BlockPos at = server.overworld().getSharedSpawnPos();
            server.overworld().setChunkForced(at.getX() >> 4, at.getZ() >> 4, true);
        });
        int[] ticks = {0};
        BarelyCoreEvents.serverTick(server -> {
            if (result < 0 && ticks[0] < 6) {
                // chunks load on other threads and a game test server's ticks are unthrottled, so give them real time
                try {
                    Thread.sleep(700);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            if (result >= 0 || ++ticks[0] < 2
                    || !server.overworld().areEntitiesLoaded(ChunkPos.asLong(server.overworld().getSharedSpawnPos()))) {
                return;
            }
            try {
                run(server);
            } catch (RuntimeException | Error ex) {
                LOGGER.error("self test crashed", ex);
                check("no_crash", false);
            }
            LOGGER.info("SELFTEST DONE failures={}", failures);
            result = failures;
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
        var profile = new com.mojang.authlib.GameProfile(UUID.nameUUIDFromBytes("arcarmor-selftest".getBytes()), "ArcArmorTest");
        ServerPlayer fake = new ServerPlayer(level.getServer(), level, profile);
        fake.connection = new net.minecraft.server.network.ServerGamePacketListenerImpl(level.getServer(),
                new net.minecraft.network.Connection(net.minecraft.network.protocol.PacketFlow.SERVERBOUND), fake);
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
        player.getInventory().setItem(slot, new ItemStack(BuiltInRegistries.ITEM.get(new ResourceLocation(id)), count));
    }

    private static int energy(ServerPlayer player, ArmorPiece piece) {
        return ArcDrillItem.energy(Worn.stack(player, piece));
    }

    private static void fit(ServerPlayer player, ArmorPiece piece, Map<String, Integer> chips) {
        String name = "singularity_" + piece.name().toLowerCase(java.util.Locale.ROOT);
        player.setItemSlot(ArcArmorItem.slot(piece), piece(name, 5_000_000, chips));
    }

    /** The amount of one of the mod's speed modifiers on the player, 0 without it. */
    private static double speed(ServerPlayer player, String chip) {
        AttributeModifier modifier = player.getAttribute(Attributes.MOVEMENT_SPEED)
                .getModifier(UUID.nameUUIDFromBytes(("arcarmor:chip/" + chip).getBytes(StandardCharsets.UTF_8)));
        return modifier == null ? 0 : modifier.getAmount();
    }

    /** The armor points a stack gives in its slot. */
    private static double armorPoints(ItemStack stack, EquipmentSlot slot) {
        return stack.getAttributeModifiers(slot).get(Attributes.ARMOR).stream().mapToDouble(AttributeModifier::getAmount).sum();
    }

    /** A new player is safe for its first three seconds; the checks that go through vanilla damage are not about that. */
    private static void vulnerable(ServerPlayer player) {
        try {
            var field = ServerPlayer.class.getDeclaredField("spawnInvulnerableTime");
            field.setAccessible(true);
            field.setInt(player, 0);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
        player.invulnerableTime = 0;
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
        check("respiration_chip", EnchantmentHelper.getRespiration(player) == 3);
        check("aqua_affinity_chip", EnchantmentHelper.hasAquaAffinity(player));
        check("night_vision_chip", player.hasEffect(net.minecraft.world.effect.MobEffects.NIGHT_VISION));
        check("swift_sneak_chip", Math.abs(EnchantmentHelper.getSneakingSpeedBonus(player) - 0.45F) < 1e-4);
        check("speed_chip", is(speed(player, "speed"), 0.20));
        check("step_assist_chip", player.maxUpStep() == 1.1F);
        check("depth_strider_chip", EnchantmentHelper.getDepthStrider(player) == 3);
        // a jump and a fall through vanilla's own methods, so the loader's hooks are part of the check
        player.setDeltaMovement(net.minecraft.world.phys.Vec3.ZERO);
        player.jumpFromGround();
        check("jump_chip", Math.abs(player.getDeltaMovement().y - 0.54) < 1e-3);
        player.setDeltaMovement(net.minecraft.world.phys.Vec3.ZERO);
        ModContent.SETTINGS.set(Worn.stack(player, ArmorPiece.HELMET), Map.of("shield", 0));
        vulnerable(player);
        player.setHealth(20.0F);
        player.causeFallDamage(13.0F, 1.0F, level.damageSources().fall());
        check("feather_falling_and_jump_soften_a_fall", Math.abs(player.getHealth() - 16.0F) < 0.01F);
        player.setHealth(20.0F);

        fit(player, ArmorPiece.BOOTS, Map.of("soul_speed", 2));
        BlockPos under = base.below();
        var was = level.getBlockState(under);
        level.setBlockAndUpdate(under, net.minecraft.world.level.block.Blocks.SOUL_SOIL.defaultBlockState());
        ArmorSystem.tick(player);
        check("soul_speed_chip", is(speed(player, "soul_speed"), 0.85));
        check("soul_speed_footing", EnchantmentHelper.hasSoulSpeed(player));
        level.setBlockAndUpdate(under, net.minecraft.world.level.block.Blocks.STONE.defaultBlockState());
        ArmorSystem.tick(player);
        check("soul_speed_ends_off_soul_blocks", is(speed(player, "soul_speed"), 0));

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
        ModContent.SETTINGS.set(Worn.stack(player, ArmorPiece.LEGGINGS), Map.of("magnet_range", 2));
        ArmorSystem.magnet(player);
        check("magnet_range_setting_limits_the_pull", drop.distanceToSqr(player) > 9);
        drop.discard();

        for (ArmorPiece piece : ArmorPiece.values()) {
            player.setItemSlot(ArcArmorItem.slot(piece), ItemStack.EMPTY);
        }
        ArmorSystem.tick(player);
        check("chips_end_when_armor_comes_off", EnchantmentHelper.getRespiration(player) == 0 && is(speed(player, "speed"), 0)
                && player.maxUpStep() == 0.6F);
    }

    private static void run(MinecraftServer server) {
        check("mod_loaded", BarelyCoreMods.isLoaded(ArcArmor.MODID));
        check("arcdriller_loaded", BarelyCoreMods.isLoaded("arcdriller"));
        ServerLevel level = server.overworld();
        BlockPos base = level.getSharedSpawnPos().atY(200);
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
        for (var recipe : server.getRecipeManager().getRecipes()) {
            ResourceLocation id = recipe.getId();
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
        for (ItemStack stack : player.getInventory().items) {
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
        check("unpowered_is_leather_grade", armorPoints(dead, EquipmentSlot.CHEST) == 3);
        ArcDrillItem.setEnergy(dead, 1_000);
        ArmorSystem.refreshAttributes(dead);
        check("power_brings_the_armor_back", armorPoints(dead, EquipmentSlot.CHEST) == 8);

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
        Zombie zombie = EntityType.ZOMBIE.create(level);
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
        Zombie attacker = EntityType.ZOMBIE.create(level);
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

        // the same through vanilla's damage and death, so the loader's hooks are part of the check
        wear(player, "singularity", 5_000_000, Map.of());
        vulnerable(player);
        player.setHealth(20.0F);
        player.hurt(level.damageSources().magic(), 10.0F);
        check("vanilla_damage_goes_through_the_shield", Math.abs(player.getHealth() - 19.0F) < 0.05F);
        var profile = new com.mojang.authlib.GameProfile(UUID.nameUUIDFromBytes("arcarmor-selftest-2".getBytes()), "ArcArmorTest2");
        ServerPlayer second = new ServerPlayer(server, level, profile);
        second.connection = new net.minecraft.server.network.ServerGamePacketListenerImpl(server,
                new net.minecraft.network.Connection(net.minecraft.network.protocol.PacketFlow.SERVERBOUND), second);
        second.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        second.setPos(player.getX(), player.getY(), player.getZ());
        wear(second, "storm", 2_000_000, Map.of("last_stand", 1));
        ModContent.SETTINGS.set(Worn.stack(second, ArmorPiece.HELMET), Map.of("shield", 0));
        vulnerable(second);
        second.hurt(level.damageSources().magic(), 10_000.0F);
        check("vanilla_death_is_stopped_by_last_stand", second.isAlive() && second.getHealth() == 8.0F);

        // a settings button keeps all its bits on the wire
        int button = com.itmecasey.arcarmor.menu.ArmorSettingsMenu.button("color", 0xC74EBD);
        var wire = new net.minecraft.network.FriendlyByteBuf(io.netty.buffer.Unpooled.buffer());
        com.itmecasey.arcarmor.net.SettingPayload.CODEC.encode(wire, new com.itmecasey.arcarmor.net.SettingPayload(button));
        com.itmecasey.arcarmor.menu.ArmorSettingsMenu.apply(player, com.itmecasey.arcarmor.net.SettingPayload.CODEC.decode(wire).button());
        check("settings_button_survives_the_wire", Worn.setting(player, "color", 0) == 0xC74EBD);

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
        Zombie near = EntityType.ZOMBIE.create(level);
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
        var arrow = EntityType.ARROW.create(level);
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
        ItemStack battery = new ItemStack(BuiltInRegistries.ITEM.get(new ResourceLocation("arcdriller", "battery_pack")));
        ArcDrillItem.setEnergy(battery, 5_000_000);
        player.getInventory().setItem(0, battery);
        ArmorSystem.tick(player);
        check("battery_tops_up_armor", energy(player, ArmorPiece.HELMET) > 0);
    }
}
