package com.itmecasey.arcarmor.dev;

public final class DevEntry {
    private DevEntry() {
    }

    public static void install(boolean client) {
        if (!client && Boolean.getBoolean("arcarmor.selftest")) {
            SelfTest.install();
        }
        String shots = System.getenv("ARCARMOR_SHOTS");
        if (client && (System.getenv("ARCARMOR_SHOWCASE") != null || "showcase".equals(shots))) {
            Showcase.install();
        } else if (client && shots != null) {
            ArmorTour.install();
        }
    }
}
