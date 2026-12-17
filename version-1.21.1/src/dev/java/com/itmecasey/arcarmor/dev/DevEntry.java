package com.itmecasey.arcarmor.dev;

public final class DevEntry {
    private DevEntry() {
    }

    public static void install(boolean client) {
        if (!client && Boolean.getBoolean("arcarmor.selftest")) {
            SelfTest.install();
        }
        if (client && System.getenv("ARCARMOR_SHOTS") != null) {
            ArmorTour.install();
        }
    }
}
