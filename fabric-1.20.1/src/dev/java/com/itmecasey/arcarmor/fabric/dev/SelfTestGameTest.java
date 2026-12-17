package com.itmecasey.arcarmor.fabric.dev;

import com.itmecasey.arcarmor.dev.SelfTest;
// core-bypass: a development-only test; Core has no game tests
import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;

/** Keeps the game test server running until the self test has finished. Only in -PdevTools builds. */
public final class SelfTestGameTest implements FabricGameTest {
    @GameTest(template = EMPTY_STRUCTURE, timeoutTicks = 1_000_000)
    public void selftest(GameTestHelper helper) {
        helper.succeedWhen(() -> {
            if (SelfTest.failures() < 0) {
                throw new GameTestAssertException("still running");
            }
        });
    }
}
