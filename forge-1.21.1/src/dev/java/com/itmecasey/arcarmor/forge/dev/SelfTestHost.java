package com.itmecasey.arcarmor.forge.dev;

import com.itmecasey.arcarmor.ArcArmor;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
// core-bypass: dev only, Core has no game test registration
import net.minecraftforge.event.RegisterGameTestsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.gametest.GameTestHolder;

/**
 * Runs the self test on the game test server, which is headless. That server stops as soon as its tests are over, so this
 * one test never finishes: the self test halts the server itself.
 */
@GameTestHolder(ArcArmor.MODID)
@Mod.EventBusSubscriber(modid = ArcArmor.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class SelfTestHost {
    private SelfTestHost() {
    }

    @SubscribeEvent
    public static void register(RegisterGameTestsEvent event) {
        event.register(SelfTestHost.class);
    }

    @GameTest(template = "minecraft:igloo/top", timeoutTicks = 100_000)
    public static void host(GameTestHelper helper) {
    }
}
