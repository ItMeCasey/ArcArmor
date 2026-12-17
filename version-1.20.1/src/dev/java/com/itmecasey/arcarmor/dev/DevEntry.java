package com.itmecasey.arcarmor.dev;

/** Starts the dev checks when the build has them (-PdevTools) and they were asked for. Every loader calls this by reflection. */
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
