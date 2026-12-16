package com.itmecasey.arcarmor;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
            assertEquals(tier.setAbsorption() / 100.0, ArmorRules.absorption(worn), 1e-9);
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

    @Test
    void aHeartCostsTheTiersPrice() {
        assertEquals(new ArmorRules.Absorbed(2.0, 5_000), ArmorRules.absorb(2.0, 5_000, 100_000));
        assertEquals(new ArmorRules.Absorbed(1.0, 2_500), ArmorRules.absorb(10.0, 5_000, 2_500));
        assertEquals(new ArmorRules.Absorbed(0, 0), ArmorRules.absorb(10.0, 5_000, 0));
    }

    @Test
    void theReserveIsNeverSpendable() {
        assertEquals(0, ArmorRules.spendable(25_000, 250_000));
        assertEquals(225_000, ArmorRules.spendable(250_000, 250_000));
    }

    @Test
    void poolingLosesNothing() {
        assertArrayEquals(new int[] {50, 100}, ArmorRules.pool(new int[] {150, 0}, new int[] {100, 200}));
        int[] odd = ArmorRules.pool(new int[] {7, 0, 0}, new int[] {10, 10, 10});
        assertEquals(7, odd[0] + odd[1] + odd[2]);
    }

    @Test
    void everyPieceFitsTheTablesTwelveSlots() {
        for (ArmorTier tier : ArmorTier.values()) {
            for (ArmorPiece piece : ArmorPiece.values()) {
                assertTrue(ArmorNames.slots(tier, piece).size() <= 12, tier + " " + piece);
            }
        }
    }

    @Test
    void abilitiesUnlockByTier() {
        assertTrue(ArmorNames.slots(ArmorTier.SINGULARITY, ArmorPiece.CHESTPLATE).contains("flight"));
        assertTrue(!ArmorNames.slots(ArmorTier.STORM, ArmorPiece.CHESTPLATE).contains("flight"));
        assertTrue(ArmorNames.slots(ArmorTier.STORM, ArmorPiece.CHESTPLATE).contains("pushback"));
        assertTrue(!ArmorNames.slots(ArmorTier.ARC, ArmorPiece.CHESTPLATE).contains("pushback"));
    }
}
