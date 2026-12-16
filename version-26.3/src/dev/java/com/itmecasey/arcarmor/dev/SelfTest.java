package com.itmecasey.arcarmor.dev;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.barelycore.api.compat.BarelyCoreMods;
import com.itmecasey.barelycore.api.event.BarelyCoreEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Headless server check, run once at server start. Ends with {@code SELFTEST DONE failures=N} and stops the server. */
public final class SelfTest {
    private static final Logger LOGGER = LoggerFactory.getLogger("ArcArmor");
    private static int failures;

    private SelfTest() {
    }

    public static void install() {
        BarelyCoreEvents.serverStarted(server -> {
            check("mod_loaded", BarelyCoreMods.isLoaded(ArcArmor.MODID));
            check("arcdriller_loaded", BarelyCoreMods.isLoaded("arcdriller"));
            LOGGER.info("SELFTEST DONE failures={}", failures);
            server.halt(false);
        });
    }

    private static void check(String name, boolean ok) {
        if (!ok) {
            failures++;
        }
        LOGGER.info("SELFTEST {} {}", ok ? "PASS" : "FAIL", name);
    }
}
