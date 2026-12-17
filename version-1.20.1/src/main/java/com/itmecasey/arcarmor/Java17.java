package com.itmecasey.arcarmor;

/** Stand-ins for the Java 21 calls the shared code uses; the build swaps them in (see common-java17.gradle). */
public final class Java17 {
    private Java17() {
    }

    public static int clamp(long value, int min, int max) {
        return (int) Math.min(max, Math.max(min, value));
    }

    public static double clamp(double value, double min, double max) {
        return Math.min(max, Math.max(min, value));
    }
}
