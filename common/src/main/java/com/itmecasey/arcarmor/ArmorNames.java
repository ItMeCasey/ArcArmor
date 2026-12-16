package com.itmecasey.arcarmor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Item and augment names. */
public final class ArmorNames {
    public static final List<String> PARTS = List.of("spark_plating", "arc_plating", "storm_plating", "singularity_plating",
            "insulated_liner", "shield_emitter", "servo_joint", "visor_glass", "thruster_nozzle");

    /** The chips this mod adds and each one's highest level. Capacity, Efficiency and Speed are Arc Driller's own chips. */
    public static final Map<String, Integer> OWN_CHIPS = new LinkedHashMap<>();

    static {
        for (String name : List.of("protection", "fire_protection", "blast_protection", "projectile_protection", "respiration")) {
            OWN_CHIPS.put(name, 5);
        }
        OWN_CHIPS.put("aqua_affinity", 1);
        OWN_CHIPS.put("night_vision", 1);
        OWN_CHIPS.put("thorns", 5);
        OWN_CHIPS.put("pushback", 5);
        OWN_CHIPS.put("flight", 5);
        OWN_CHIPS.put("last_stand", 1);
        OWN_CHIPS.put("swift_sneak", 5);
        OWN_CHIPS.put("step_assist", 2);
        OWN_CHIPS.put("magnet", 5);
        OWN_CHIPS.put("feather_falling", 5);
        OWN_CHIPS.put("depth_strider", 3);
        OWN_CHIPS.put("frost_walker", 2);
        OWN_CHIPS.put("soul_speed", 3);
        OWN_CHIPS.put("jump", 5);
    }

    private ArmorNames() {
    }

    public static String item(ArmorTier tier, ArmorPiece piece) {
        return (tier.name() + "_" + piece.name()).toLowerCase(Locale.ROOT);
    }

    /** The augments one piece takes, in chip slot order. */
    public static List<String> slots(ArmorTier tier, ArmorPiece piece) {
        List<String> slots = new ArrayList<>(List.of("protection", "fire_protection", "blast_protection",
                "projectile_protection", "capacity", "efficiency"));
        switch (piece) {
            case HELMET -> slots.addAll(List.of("respiration", "aqua_affinity", "night_vision"));
            case CHESTPLATE -> {
                slots.add("thorns");
                if (tier.ordinal() >= ArmorTier.STORM.ordinal()) {
                    slots.addAll(List.of("pushback", "last_stand"));
                }
                if (tier == ArmorTier.SINGULARITY) {
                    slots.add("flight");
                }
            }
            case LEGGINGS -> slots.addAll(List.of("swift_sneak", "speed", "step_assist", "magnet"));
            case BOOTS -> slots.addAll(List.of("feather_falling", "depth_strider", "frost_walker", "soul_speed", "jump"));
        }
        return List.copyOf(slots);
    }

    public static List<String> items() {
        List<String> names = new ArrayList<>();
        for (ArmorTier tier : ArmorTier.values()) {
            for (ArmorPiece piece : ArmorPiece.values()) {
                names.add(item(tier, piece));
            }
        }
        OWN_CHIPS.keySet().forEach(chip -> names.add(chip + "_upgrade"));
        names.addAll(PARTS);
        return names;
    }
}
