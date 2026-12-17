package com.itmecasey.arcarmor.forge;

import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.client.ArmorEffects;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityTypes;
// core-bypass: Core has no HUD layers
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
// core-bypass: Core has no entity render layers
import net.minecraftforge.client.event.EntityRenderersEvent;
// core-bypass: Core has no entity render events
import net.minecraftforge.client.event.RenderLivingEvent;
// core-bypass: Core has no frame events
import net.minecraftforge.event.TickEvent;

/** Client-only hooks: the armor layer, the HUD, straight legs in flight and no flinch while the shield takes fire. */
public final class ForgeArmorClient {
    private ForgeArmorClient() {
    }

    public static void init() {
        ArcArmorClient.init();
        EntityRenderersEvent.AddLayers.BUS.addListener(ForgeArmorClient::layers);
        AddGuiOverlayLayersEvent.BUS.addListener(event -> event.getLayeredDraw()
                .add(Identifier.fromNamespaceAndPath("arcarmor", "armor_hud"), (graphics, delta) -> ArmorHud.draw(graphics)));
        TickEvent.RenderTickEvent.Pre.BUS.addListener(event -> ArmorEffects.steady(Minecraft.getInstance()));
        RenderLivingEvent.Pre.BUS.addListener(event -> {
            if (event.getState() instanceof AvatarRenderState avatar && ArmorEffects.thrusting(avatar.id)) {
                avatar.walkAnimationSpeed = 0;
            }
            return false;
        });
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void layers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getModelTypes()) {
            add(event.getPlayerRenderer(skin));
            add(event.getMannequinRenderer(skin));
        }
        add(event.getEntityRenderer((net.minecraft.world.entity.EntityType) EntityTypes.ARMOR_STAND));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void add(Object renderer) {
        if (renderer instanceof LivingEntityRenderer living) {
            living.addLayer(new ArmorLayer(living));
        }
    }
}
