package com.itmecasey.arcarmor;

/** The four tiers and their base numbers. See PLAN.md. */
public enum ArmorTier {
    SPARK(40, 5_000, 250_000, 2),
    ARC(60, 4_000, 750_000, 3),
    STORM(80, 3_000, 2_000_000, 4),
    SINGULARITY(90, 2_000, 5_000_000, 5);

    private final int setAbsorption;
    private final int energyPerHeart;
    private final int capacity;
    public final int maxChipLevel;

    ArmorTier(int setAbsorption, int energyPerHeart, int capacity, int maxChipLevel) {
        this.setAbsorption = setAbsorption;
        this.energyPerHeart = energyPerHeart;
        this.capacity = capacity;
        this.maxChipLevel = maxChipLevel;
    }

    /** The config section of this tier. */
    public String key() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }

    /** Percent of covered damage a full set of this tier absorbs. */
    public int setAbsorption() {
        return ArmorNumbers.get(key() + ".absorption", setAbsorption);
    }

    public int energyPerHeart() {
        return ArmorNumbers.get(key() + ".energyPerHeart", energyPerHeart);
    }

    /** FE one piece holds before Capacity chips. */
    public int capacity() {
        return ArmorNumbers.get(key() + ".capacity", capacity);
    }
}
