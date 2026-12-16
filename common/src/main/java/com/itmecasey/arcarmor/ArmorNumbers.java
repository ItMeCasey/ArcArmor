package com.itmecasey.arcarmor;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/** The numbers a pack can change. Each has a default here and reads its config value once the game has installed one. */
public final class ArmorNumbers {
    private static final Map<String, Supplier<Integer>> VALUES = new HashMap<>();

    private ArmorNumbers() {
    }

    public static void install(String key, Supplier<Integer> value) {
        VALUES.put(key, value);
    }

    public static int get(String key, int fallback) {
        Supplier<Integer> value = VALUES.get(key);
        return value == null ? fallback : value.get();
    }
}
