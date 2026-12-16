package com.itmecasey.arcarmor;

import java.util.Map;

/** Armor math with no Minecraft classes, so it is unit tested. */
public final class ArmorRules {
    private ArmorRules() {
    }

    /** Fraction of covered damage absorbed by the worn, powered pieces. Mixed tiers add up. */
    public static double absorption(Map<ArmorPiece, ArmorTier> worn) {
        int total = 0;
        for (Map.Entry<ArmorPiece, ArmorTier> e : worn.entrySet()) {
            total += e.getKey().share * e.getValue().setAbsorption;
        }
        return total / 10_000.0;
    }
}
