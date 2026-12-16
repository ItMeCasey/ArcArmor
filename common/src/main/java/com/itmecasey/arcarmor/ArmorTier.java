package com.itmecasey.arcarmor;

/** The four tiers and their base numbers. See PLAN.md. */
public enum ArmorTier {
    SPARK(40, 5_000, 250_000, 2),
    ARC(60, 4_000, 750_000, 3),
    STORM(80, 3_000, 2_000_000, 4),
    SINGULARITY(90, 2_000, 5_000_000, 5);

    /** Percent of covered damage a full set of this tier absorbs. */
    public final int setAbsorption;
    public final int energyPerHeart;
    /** FE one piece holds before Capacity chips. */
    public final int capacity;
    public final int maxChipLevel;

    ArmorTier(int setAbsorption, int energyPerHeart, int capacity, int maxChipLevel) {
        this.setAbsorption = setAbsorption;
        this.energyPerHeart = energyPerHeart;
        this.capacity = capacity;
        this.maxChipLevel = maxChipLevel;
    }
}
