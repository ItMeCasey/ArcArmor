package com.itmecasey.arcarmor;

import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcarmor.net.EffectPayload;
import com.itmecasey.arcarmor.script.ScriptEvents;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.arcdriller.item.BatteryPackItem;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/** Everything powered armor does on the server: charging, pooling, chips, pushback, flight, the shield and Last Stand. */
public final class ArmorSystem {
    private static final class State {
        int pushbackCooldown;
        long lastStandReady;
        boolean flightGranted;
        boolean slowFall;
        int flyingTicks;
        long lastFire = -1000;
    }

    private static final Map<UUID, State> STATES = new HashMap<>();

    private ArmorSystem() {
    }

    public static void tick(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            tick(player);
        }
    }

    /** One tick for one player. The self test calls this for its fake player. */
    public static void tick(ServerPlayer player) {
        State state = STATES.computeIfAbsent(player.getUUID(), id -> new State());
        if (!player.isAlive() || player.isSpectator()) {
            return;
        }
        topUp(player);
        if (player.tickCount % 10 == 0) {
            pool(player);
        }
        for (ArmorPiece piece : ArmorPiece.values()) {
            refreshAttributes(Worn.stack(player, piece));
        }
        chips(player);
        if (player.tickCount % 5 == 0) {
            magnet(player);
        }
        if (state.pushbackCooldown > 0) {
            state.pushbackCooldown--;
        } else {
            state.pushbackCooldown = pushback(player);
        }
        flight(player, state);
    }

    private static void topUp(ServerPlayer player) {
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (stack.isEmpty()) {
                continue;
            }
            int room = Math.min(ArmorRules.TOP_UP_PER_TICK, ArcDrillItem.capacity(stack) - ArcDrillItem.energy(stack));
            if (room <= 0) {
                continue;
            }
            for (ItemStack carried : player.getInventory().items) {
                if (room > 0 && carried.getItem() instanceof BatteryPackItem) {
                    int taken = Math.min(room, BatteryPackItem.stored(carried));
                    if (taken > 0) {
                        BatteryPackItem.store(carried, BatteryPackItem.stored(carried) - taken);
                        ArcDrillItem.setEnergy(stack, ArcDrillItem.energy(stack) + taken);
                        room -= taken;
                    }
                }
            }
        }
    }

    public static void pool(ServerPlayer player) {
        if (!Worn.fullSet(player)) {
            return;
        }
        ArmorPiece[] pieces = ArmorPiece.values();
        int[] energy = new int[pieces.length];
        int[] capacity = new int[pieces.length];
        for (int i = 0; i < pieces.length; i++) {
            ItemStack stack = Worn.stack(player, pieces[i]);
            energy[i] = ArcDrillItem.energy(stack);
            capacity[i] = ArcDrillItem.capacity(stack);
        }
        int[] shared = ArmorRules.pool(energy, capacity);
        for (int i = 0; i < pieces.length; i++) {
            if (shared[i] != energy[i]) {
                ArcDrillItem.setEnergy(Worn.stack(player, pieces[i]), shared[i]);
            }
        }
    }

    /** A piece without power is weak plain armor. */
    public static void refreshAttributes(ItemStack stack) {
        if (stack.getItem() instanceof ArcArmorItem armor) {
            armor.refreshAttributes(stack);
        }
    }

    /** The id vanilla gives the speed Soul Speed adds on soul blocks. */
    private static final UUID VANILLA_SOUL_SPEED = UUID.fromString("87f46a96-686f-4796-b035-22e16ee9e038");

    private static void speed(ServerPlayer player, String name, double amount) {
        AttributeInstance instance = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (instance == null) {
            return;
        }
        String key = "arcarmor:chip/" + name;
        UUID id = UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));
        AttributeModifier current = instance.getModifier(id);
        if (amount == 0) {
            if (current != null) {
                instance.removeModifier(id);
            }
        } else if (current == null || Math.abs(current.getAmount() - amount) > 1e-9) {
            instance.removeModifier(id);
            instance.addTransientModifier(new AttributeModifier(id, key, amount, AttributeModifier.Operation.MULTIPLY_BASE));
        }
    }

    private static void chips(ServerPlayer player) {
        ArmorPiece head = ArmorPiece.HELMET, legs = ArmorPiece.LEGGINGS, feet = ArmorPiece.BOOTS;
        // respiration, aqua affinity, swift sneak, depth strider, feather falling and jump are in ChipEffects
        ChipEffects.step(player);
        double boost = 0.10 * Worn.level(player, legs, "speed");
        speed(player, "speed", boost);
        int soul = Worn.level(player, feet, "soul_speed");
        boolean onSoul = soul > 0 && player.level().getBlockState(player.blockPosition().below()).is(BlockTags.SOUL_SPEED_BLOCKS);
        if (soul > 0 && !onSoul) {
            onSoul = player.level().getBlockState(player.blockPosition()).is(BlockTags.SOUL_SPEED_BLOCKS);
        }
        double extra = 0;
        AttributeInstance instance = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (onSoul && instance != null) {
            // the soul sand footing is the vanilla enchantment, which adds some speed of its own: top it up to the chip's number
            AttributeModifier vanilla = instance.getModifier(VANILLA_SOUL_SPEED);
            double base = instance.getBaseValue();
            double added = vanilla == null ? 0 : vanilla.getAmount();
            extra = base * (1 + boost + 0.35 + 0.25 * soul) / (base + added) - 1 - boost;
        }
        speed(player, "soul_speed", extra);

        if (player.tickCount % 20 == 0 && Worn.on(player, "night_vision") && Worn.level(player, head, "night_vision") > 0
                && Worn.spend(player, head, 20)) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 260, 0, true, false, true));
        }
        int frost = Worn.level(player, feet, "frost_walker");
        if (frost > 0 && player.onGround() && !player.isPassenger() && player.tickCount % 2 == 0) {
            ServerLevel level = player.serverLevel();
            int radius = 2 + frost;
            BlockPos center = player.blockPosition().below();
            for (BlockPos pos : BlockPos.betweenClosed(center.offset(-radius, 0, -radius), center.offset(radius, 0, radius))) {
                if (pos.distSqr(center) <= radius * radius && level.getBlockState(pos).is(Blocks.WATER)
                        && level.getFluidState(pos).isSource() && level.getBlockState(pos.above()).isAir()) {
                    level.setBlockAndUpdate(pos, Blocks.FROSTED_ICE.defaultBlockState());
                    level.scheduleTick(pos.immutable(), Blocks.FROSTED_ICE, 60 + player.getRandom().nextInt(60));
                }
            }
        }
    }

    public static void magnet(ServerPlayer player) {
        int level = Worn.level(player, ArmorPiece.LEGGINGS, "magnet");
        if (level <= 0 || !Worn.on(player, "magnet") || player.isShiftKeyDown()) {
            return;
        }
        double radius = Math.min(ArmorRules.magnetRadius(level), Worn.setting(player, "magnet_range", 8));
        ItemStack legs = Worn.stack(player, ArmorPiece.LEGGINGS);
        int cost = (int) (ArmorRules.magnetFePerStack()
                * ArmorRules.efficiency(((ArcArmorItem) legs.getItem()).level(legs, "efficiency")));
        List<ItemEntity> items = player.level().getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(radius),
                item -> item.isAlive() && !item.hasPickUpDelay() && item.distanceToSqr(player) > 1.5);
        for (ItemEntity item : items) {
            if (!Worn.spend(player, ArmorPiece.LEGGINGS, cost)) {
                return;
            }
            item.setPos(player.getX(), player.getY() + 0.3, player.getZ());
            item.setDeltaMovement(Vec3.ZERO);
        }
    }

    private static void announce(String event, ServerPlayer player, String subject, double amount) {
        if (ScriptEvents.heard(event)) {
            BlockPos pos = player.blockPosition();
            ScriptEvents.fire(new ScriptEvents.Event(event, player.getName().getString(),
                    player.level().dimension().location().toString(), pos.getX(), pos.getY(), pos.getZ(), subject, amount));
        }
    }

    private static boolean boss(Entity entity) {
        return entity instanceof WitherBoss || entity instanceof EnderDragon || entity instanceof Warden;
    }

    /** Throws back hostile mobs in range and returns the cooldown that started, or 0 if nothing was close. */
    public static int pushback(ServerPlayer player) {
        int level = Worn.level(player, ArmorPiece.CHESTPLATE, "pushback");
        if (level <= 0 || !Worn.on(player, "pushback")) {
            return 0;
        }
        double most = ArmorRules.pushbackRadius(level);
        double radius = Math.min(most, Worn.setting(player, "pushback_radius", (int) most));
        ItemStack chest = Worn.stack(player, ArmorPiece.CHESTPLATE);
        int cost = (int) (ArmorRules.pushbackFePerMob()
                * ArmorRules.efficiency(((ArcArmorItem) chest.getItem()).level(chest, "efficiency")));
        int pushed = 0;
        Vec3 deflected = null;
        for (LivingEntity mob : player.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(radius),
                e -> e instanceof Enemy && e.isAlive() && !boss(e))) {
            if (mob.distanceTo(player) > radius + mob.getBbWidth() / 2 || !Worn.spend(player, ArmorPiece.CHESTPLATE, cost)) {
                continue;
            }
            fling(player, mob, 1.3);
            pushed++;
        }
        if (level >= 4) {
            for (Projectile shot : player.level().getEntitiesOfClass(Projectile.class, player.getBoundingBox().inflate(radius),
                    p -> p.isAlive() && p.getOwner() != player)) {
                Vec3 motion = shot.getDeltaMovement();
                Vec3 toward = player.getEyePosition().subtract(shot.position());
                if (motion.lengthSqr() > 0.04 && motion.dot(toward) > 0 && Worn.spend(player, ArmorPiece.CHESTPLATE, cost)) {
                    shot.setDeltaMovement(motion.scale(-0.6));
                    if (shot instanceof AbstractHurtingProjectile fireball) {
                        // fireballs here keep accelerating along their own direction, so that turns too
                        fireball.xPower = -fireball.xPower;
                        fireball.yPower = -fireball.yPower;
                        fireball.zPower = -fireball.zPower;
                    }
                    shot.hasImpulse = true;
                    deflected = toward.scale(-1);
                }
            }
        }
        if (deflected != null) {
            // a shot turned away is a hit on the shield, not a pushback
            EffectPayload.send(player, EffectPayload.SHIELD_HIT, deflected, 0);
            ModSounds.play(player, "shield_hit", 0.7F);
        }
        if (pushed == 0) {
            return deflected == null ? 0 : ArmorRules.pushbackCooldownTicks(level);
        }
        burst(player, radius);
        announce("pushback", player, "", pushed);
        return ArmorRules.pushbackCooldownTicks(level);
    }

    private static void fling(LivingEntity from, LivingEntity mob, double strength) {
        Vec3 away = mob.position().subtract(from.position());
        double length = Math.max(0.001, Math.sqrt(away.x * away.x + away.z * away.z));
        mob.setDeltaMovement(away.x / length * strength, 0.42, away.z / length * strength);
        mob.hasImpulse = true;
        mob.hurtMarked = true;
    }

    private static void burst(ServerPlayer player, double radius) {
        EffectPayload.send(player, EffectPayload.PUSHBACK, Vec3.ZERO, (float) radius);
        ModSounds.play(player, "pushback", 0.7F);
    }

    public static void flight(ServerPlayer player) {
        flight(player, STATES.computeIfAbsent(player.getUUID(), id -> new State()));
    }

    private static void flight(ServerPlayer player, State state) {
        var abilities = player.getAbilities();
        boolean wasFlying = state.flyingTicks > 0;
        flightTick(player, state);
        if (abilities.flying && state.flightGranted) {
            if (state.flyingTicks == 0) {
                ModSounds.play(player, "flight_start", 0.7F);
            } else if (state.flyingTicks % 80 == 0) {
                ModSounds.play(player, "flight_loop", 0.35F);
            }
            state.flyingTicks++;
        } else {
            state.flyingTicks = 0;
            if (wasFlying) {
                ModSounds.play(player, state.slowFall ? "low_power" : "flight_stop", 0.7F);
            }
        }
    }

    private static void flightTick(ServerPlayer player, State state) {
        var abilities = player.getAbilities();
        boolean creative = player.isCreative();
        int level = Worn.level(player, ArmorPiece.CHESTPLATE, "flight");
        ItemStack chest = Worn.stack(player, ArmorPiece.CHESTPLATE);
        boolean enough = level > 0 && Worn.on(player, "flight")
                && ArmorRules.spendable(ArcDrillItem.energy(chest), ArcDrillItem.capacity(chest)) > 0;
        if (enough && !creative) {
            float speed = ArmorRules.flightSpeed(level, Worn.setting(player, "flight_speed", 100));
            if (!abilities.mayfly || abilities.getFlyingSpeed() != speed) {
                abilities.mayfly = true;
                abilities.setFlyingSpeed(speed);
                player.onUpdateAbilities();
            }
            state.flightGranted = true;
            if (abilities.flying && player.tickCount % 20 == 0) {
                Worn.spend(player, ArmorPiece.CHESTPLATE, ArmorRules.flightCost(level,
                        ((ArcArmorItem) chest.getItem()).level(chest, "efficiency")));
            }
            if (abilities.flying && player.tickCount % 5 == 0) {
                EffectPayload.send(player, EffectPayload.THRUST, Vec3.ZERO, 0);
            }
        } else if (state.flightGranted) {
            state.flightGranted = false;
            if (!creative) {
                state.slowFall = abilities.flying;
                abilities.mayfly = false;
                abilities.flying = false;
                abilities.setFlyingSpeed(0.05F);
                player.onUpdateAbilities();
            }
        }
        if (state.slowFall) {
            if (player.onGround() || player.isInWater() || creative) {
                state.slowFall = false;
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 10, 0, true, false, true));
                player.fallDistance = 0;
            }
        }
    }

    /** True if the shield takes a share of this kind of damage. */
    public static boolean covered(DamageSource source) {
        return !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && !source.is(DamageTypes.DROWN) && !source.is(DamageTypes.STARVE)
                && !source.is(DamageTypes.FELL_OUT_OF_WORLD) && !source.is(DamageTypes.GENERIC_KILL);
    }

    /** Runs the shield, Thorns and lightning immunity on damage about to be dealt. Returns the damage that still gets through. */
    public static float damage(ServerPlayer player, DamageSource source, float amount) {
        if (amount <= 0 || player.isCreative() || player.isSpectator()) {
            return amount;
        }
        if (source.is(DamageTypes.LIGHTNING_BOLT) && lightningProof(player)) {
            return 0;
        }
        int thorns = Worn.level(player, ArmorPiece.CHESTPLATE, "thorns");
        if (thorns > 0 && source.getEntity() instanceof LivingEntity attacker && attacker != player
                && !source.is(DamageTypes.THORNS) && Worn.spend(player, ArmorPiece.CHESTPLATE, 200)) {
            attacker.hurt(player.damageSources().thorns(player), 1.0F + thorns);
            ModSounds.play(attacker, "thorns_zap", 0.6F);
            player.serverLevel().sendParticles(ParticleTypes.ELECTRIC_SPARK, attacker.getX(), attacker.getY() + attacker.getBbHeight() / 2,
                    attacker.getZ(), 12, 0.3, 0.4, 0.3, 0.2);
        }
        if (!covered(source) || !Worn.on(player, "shield")) {
            return amount;
        }
        double absorbed = 0;
        boolean shieldWasUp = shieldLeft(player) > 0;
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (!Worn.powered(stack)) {
                continue;
            }
            ArcArmorItem armor = (ArcArmorItem) stack.getItem();
            double price = armor.tier().energyPerHeart() * ArmorRules.efficiency(armor.level(stack, "efficiency"))
                    * ArmorRules.protection(armor.level(stack, "protection"));
            if (source.is(DamageTypeTags.IS_FIRE)) {
                price *= ArmorRules.protection(armor.level(stack, "fire_protection"));
            }
            if (source.is(DamageTypeTags.IS_EXPLOSION)) {
                price *= ArmorRules.protection(armor.level(stack, "blast_protection"));
            }
            if (source.is(DamageTypeTags.IS_PROJECTILE)) {
                price *= ArmorRules.protection(armor.level(stack, "projectile_protection"));
            }
            double wanted = amount * piece.share * armor.tier().setAbsorption() / 10_000.0;
            int energy = ArcDrillItem.energy(stack);
            ArmorRules.Absorbed part = ArmorRules.absorb(wanted, Math.max(1, price),
                    ArmorRules.spendable(energy, ArcDrillItem.capacity(stack)));
            if (part.cost() > 0) {
                ArcDrillItem.setEnergy(stack, energy - part.cost());
                absorbed += part.damage();
            }
        }
        if (absorbed > 0) {
            Vec3 from = source.getSourcePosition();
            Vec3 toward = from == null ? Vec3.ZERO : from.subtract(player.position());
            boolean broke = shieldWasUp && shieldLeft(player) <= 0;
            // fire comes in every few ticks: the shield shows it once, and again only after a break from it
            boolean show = true;
            if (source.is(DamageTypeTags.IS_FIRE)) {
                State state = STATES.computeIfAbsent(player.getUUID(), id -> new State());
                long now = player.level().getGameTime();
                show = now - state.lastFire > 40;
                state.lastFire = now;
                EffectPayload.send(player, EffectPayload.STEADY, Vec3.ZERO, 0);
            }
            if (broke || show) {
                EffectPayload.send(player, broke ? EffectPayload.SHIELD_BREAK : EffectPayload.SHIELD_HIT, toward, 0);
            }
            if (broke) {
                ModSounds.play(player, "shield_break", 0.9F);
            }
            announce("absorbed", player, source.getMsgId(), absorbed);
            if (!broke && show) {
                ModSounds.play(player, "shield_hit", 0.7F);
            }
        }
        return (float) (amount - absorbed);
    }

    /** FE the worn set can still spend on the shield. */
    private static long shieldLeft(ServerPlayer player) {
        long left = 0;
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (!stack.isEmpty()) {
                left += ArmorRules.spendable(ArcDrillItem.energy(stack), ArcDrillItem.capacity(stack));
            }
        }
        return left;
    }

    public static boolean lightningProof(LivingEntity entity) {
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(entity, piece);
            if (!Worn.powered(stack) || ((ArcArmorItem) stack.getItem()).tier().ordinal() < ArmorTier.STORM.ordinal()) {
                return false;
            }
        }
        return true;
    }

    /** Last Stand: true if the player's death was stopped. */
    public static boolean lastStand(ServerPlayer player, DamageSource source) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || Worn.level(player, ArmorPiece.CHESTPLATE, "last_stand") <= 0) {
            return false;
        }
        State state = STATES.computeIfAbsent(player.getUUID(), id -> new State());
        long now = player.level().getGameTime();
        if (now < state.lastStandReady || !Worn.spend(player, ArmorPiece.CHESTPLATE, ArmorRules.lastStandFe())) {
            return false;
        }
        state.lastStandReady = now + ArmorRules.lastStandCooldownTicks();
        player.setHealth(ArmorRules.LAST_STAND_HEALTH);
        player.clearFire();
        for (LivingEntity mob : player.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(8),
                e -> e instanceof Enemy && e.isAlive() && !boss(e))) {
            fling(player, mob, 2.0);
        }
        burst(player, 4);
        announce("last_stand", player, source.getMsgId(), ArmorRules.LAST_STAND_HEALTH);
        ModSounds.play(player, "last_stand", 1.0F);
        return true;
    }
}
