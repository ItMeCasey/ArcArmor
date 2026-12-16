package com.itmecasey.arcarmor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ArmorRulesTest {
    @Test
    void fullSetsAbsorbTheirTiersPercent() {
        for (ArmorTier tier : ArmorTier.values()) {
            Map<ArmorPiece, ArmorTier> worn = new EnumMap<>(ArmorPiece.class);
            for (ArmorPiece piece : ArmorPiece.values()) {
                worn.put(piece, tier);
            }
            assertEquals(tier.setAbsorption / 100.0, ArmorRules.absorption(worn), 1e-9);
        }
    }

    @Test
    void mixedTiersAddUp() {
        assertEquals(0.42, ArmorRules.absorption(Map.of(
                ArmorPiece.CHESTPLATE, ArmorTier.SINGULARITY, ArmorPiece.BOOTS, ArmorTier.SPARK)), 1e-9);
    }

    @Test
    void nothingWornAbsorbsNothing() {
        assertEquals(0.0, ArmorRules.absorption(Map.of()), 1e-9);
    }
}
