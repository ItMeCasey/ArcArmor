package com.itmecasey.arcarmor.fabric;

import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.fabricmc.api.ClientModInitializer;
// core-bypass: Core has no entity render layers
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
// core-bypass: Core has no HUD layers
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;

/** Fabric client entry: the armor layer on players, mannequins and armor stands, and the HUD. */
public final class FabricArcArmorClient implements ClientModInitializer {
    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void onInitializeClient() {
        ArcArmorClient.init();
        LivingEntityRenderLayerRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer || renderer instanceof ArmorStandRenderer) {
                helper.register(new ArmorLayer(renderer));
            }
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("arcarmor", "armor_hud"),
                (graphics, delta) -> ArmorHud.draw(graphics));
    }
}
