package com.itmecasey.arcarmor.neoforge;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.DevHook;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(ArcArmor.MODID)
public final class NeoForgeArcArmor {
    public NeoForgeArcArmor() {
        ArcArmor.init();
        DevHook.install(FMLEnvironment.getDist() == Dist.CLIENT);
    }
}
