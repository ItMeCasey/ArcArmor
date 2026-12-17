package com.itmecasey.arcarmor.forge.dev;

import com.itmecasey.arcarmor.dev.SelfTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** Keeps Forge's game test server running until the self test has finished, and fails it if any check did. */
// core-bypass: a development-only test; Core has no game tests
@GameTestHolder("arcarmor")
@PrefixGameTestTemplate(false)
public final class SelfTestGameTest {
    private SelfTestGameTest() {
    }

    @GameTest(template = "empty", timeoutTicks = 1_000_000)
    public static void selftest(GameTestHelper helper) {
        helper.succeedWhen(() -> {
            if (SelfTest.failures() < 0) {
                throw new GameTestAssertException("still running");
            }
        });
    }
}
