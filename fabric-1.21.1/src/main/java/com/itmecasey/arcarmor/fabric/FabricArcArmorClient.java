package com.itmecasey.arcarmor.fabric;

import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.fabricmc.api.ClientModInitializer;
// core-bypass: Core has no entity render layers
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
// core-bypass: Core has no HUD layers
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;

/** Fabric client entry: the armor layer on players and armor stands, and the HUD. */
public final class FabricArcArmorClient implements ClientModInitializer {
    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void onInitializeClient() {
        ArcArmorClient.init();
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerRenderer || renderer instanceof ArmorStandRenderer) {
                helper.register(new ArmorLayer(renderer));
            }
        });
        HudRenderCallback.EVENT.register((graphics, delta) -> ArmorHud.draw(graphics));
    }
}
