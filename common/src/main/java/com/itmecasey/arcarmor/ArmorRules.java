package com.itmecasey.arcarmor;

import java.util.Map;

/** Armor math with no Minecraft classes, so it is unit tested. */
public final class ArmorRules {
    /** Share of a piece's charge the shield never touches, kept for the flight slow fall. */
    public static final double RESERVE = 0.10;
    public static int flightFePerSecond() {
        return ArmorNumbers.get("abilities.flightFePerSecond", 200);
    }

    public static int pushbackFePerMob() {
        return ArmorNumbers.get("abilities.pushbackFePerMob", 500);
    }

    public static int magnetFePerStack() {
        return ArmorNumbers.get("abilities.magnetFePerStack", 50);
    }

    public static int lastStandFe() {
        return ArmorNumbers.get("abilities.lastStandFe", 2000000);
    }

    public static int lastStandCooldownTicks() {
        return ArmorNumbers.get("abilities.lastStandCooldownSeconds", 300) * 20;
    }

    public static final float LAST_STAND_HEALTH = 8.0F;
    /** FE a worn piece takes from carried battery packs in one tick. */
    public static final int TOP_UP_PER_TICK = 100_000;

    private ArmorRules() {
    }

    /** Fraction of covered damage absorbed by the worn, powered pieces. Mixed tiers add up. */
    public static double absorption(Map<ArmorPiece, ArmorTier> worn) {
        int total = 0;
        for (Map.Entry<ArmorPiece, ArmorTier> e : worn.entrySet()) {
            total += e.getKey().share * e.getValue().setAbsorption();
        }
        return total / 10_000.0;
    }

    /** FE one piece holds: Capacity chips multiply the tier's size by 1.5, 2, 3, 4 and 5. */
    public static int capacity(ArmorTier tier, int capacityLevel) {
        double[] times = {1, 1.5, 2, 3, 4, 5};
        return (int) (tier.capacity() * times[Math.clamp(capacityLevel, 0, 5)]);
    }

    /** What is left of an energy cost after Efficiency chips, 10% a level. */
    public static double efficiency(int level) {
        return 1.0 - 0.10 * Math.clamp(level, 0, 5);
    }

    /** What is left of the shield's cost after the Protection chip for the damage type, 10% a level. */
    public static double protection(int level) {
        return 1.0 - 0.10 * Math.clamp(level, 0, 5);
    }

    /** FE a piece may spend on the shield: everything above the reserve. */
    public static int spendable(int energy, int capacity) {
        return Math.max(0, energy - (int) (capacity * RESERVE));
    }

    /**
     * How much damage one piece absorbs and what it costs. {@code wanted} is in health points; a heart is two.
     * A piece that cannot pay for all of it absorbs what it can.
     */
    public static Absorbed absorb(double wanted, double fePerHeart, int spendable) {
        if (wanted <= 0 || spendable <= 0) {
            return new Absorbed(0, 0);
        }
        double fePerPoint = fePerHeart / 2.0;
        double damage = Math.min(wanted, spendable / fePerPoint);
        return new Absorbed(damage, (int) Math.min(spendable, Math.ceil(damage * fePerPoint)));
    }

    public record Absorbed(double damage, int cost) {
    }

    public static double armor(ArmorTier tier, ArmorPiece piece, boolean powered) {
        int[] leather = {1, 3, 2, 1};
        if (!powered) {
            return leather[piece.ordinal()];
        }
        int[][] points = {{2, 6, 5, 2}, {3, 8, 6, 3}, {3, 8, 6, 3}, {4, 9, 7, 4}};
        return points[tier.ordinal()][piece.ordinal()];
    }

    public static double toughness(ArmorTier tier) {
        return new double[] {0, 2, 3, 4}[tier.ordinal()];
    }

    public static double pushbackRadius(int level) {
        return level <= 0 ? 0 : level + 1;
    }

    public static int pushbackCooldownTicks(int level) {
        return (7 - Math.clamp(level, 1, 5)) * 20;
    }

    public static double magnetRadius(int level) {
        return level <= 0 ? 0 : 3 + (level - 1) * 1.25;
    }

    /** Flying speed as the abilities value; vanilla creative is 0.05. */
    public static float flightSpeed(int level, int percent) {
        return (float) ((0.03 + 0.01 * Math.clamp(level, 1, 5)) * Math.clamp(percent, 25, 100) / 100.0);
    }

    /** FE a second of flight at a level: each level above the first saves 10%. */
    public static int flightCost(int level, int efficiencyLevel) {
        return (int) Math.round(flightFePerSecond() * (1.0 - 0.10 * (Math.clamp(level, 1, 5) - 1)) * efficiency(efficiencyLevel));
    }

    /** Splits a pooled charge over pieces in proportion to their capacities, losing nothing. */
    public static int[] pool(int[] energy, int[] capacity) {
        long total = 0, room = 0;
        for (int i = 0; i < energy.length; i++) {
            total += energy[i];
            room += capacity[i];
        }
        int[] out = new int[energy.length];
        if (room <= 0) {
            return out;
        }
        total = Math.min(total, room);
        long given = 0;
        for (int i = 0; i < out.length; i++) {
            out[i] = (int) (total * capacity[i] / room);
            given += out[i];
        }
        for (int i = 0; given < total && i < out.length; i++) {
            int add = (int) Math.min(total - given, capacity[i] - out[i]);
            out[i] += add;
            given += add;
        }
        return out;
    }
}
