package com.itmecasey.arcarmor.fabric;

import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import net.fabricmc.api.ClientModInitializer;
// core-bypass: Core has no armor renderers
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
// core-bypass: Core has no HUD layers
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
// core-bypass: Core has no entity render layers
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;

/** Fabric client entry: the armor layer on players and armor stands in place of vanilla's armor, and the HUD. */
public final class FabricArcArmorClient implements ClientModInitializer {
    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void onInitializeClient() {
        ArcArmorClient.init();
        ModContent.items().values().stream().filter(item -> item instanceof ArcArmorItem)
                // core-bypass: Core has no armor renderers
                .forEach(item -> ArmorRenderer.register((matrices, buffers, stack, entity, slot, light, model) -> { }, item));
        // core-bypass: Core has no entity render layers
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerRenderer || renderer instanceof ArmorStandRenderer) {
                helper.register(new ArmorLayer(renderer));
            }
        });
        // core-bypass: Core has no HUD layers
        HudRenderCallback.EVENT.register((graphics, partialTick) -> {
            if (!net.minecraft.client.Minecraft.getInstance().options.hideGui) {
                ArmorHud.draw(graphics);
            }
        });
    }
}
