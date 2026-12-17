package com.itmecasey.arcarmor.neoforge;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
// core-bypass: Core has no entity render layers
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
// core-bypass: Core has no HUD layers
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/** Client-only hooks: the armor layer on players, mannequins and armor stands, and the HUD. Never loaded on a dedicated server. */
@EventBusSubscriber(modid = ArcArmor.MODID, value = Dist.CLIENT)
public final class NeoForgeArmorClient {
    private NeoForgeArmorClient() {
    }

    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void layers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getSkins()) {
            add(event.getPlayerRenderer(skin));
            add(event.getMannequinRenderer(skin));
        }
        EntityRenderer<?, ?> stand = event.getRenderer((EntityType) EntityTypes.ARMOR_STAND);
        add(stand);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void add(Object renderer) {
        if (renderer instanceof LivingEntityRenderer living) {
            living.addLayer(new ArmorLayer(living));
        }
    }

    @EventBusSubscriber(modid = ArcArmor.MODID, value = Dist.CLIENT)
    public static final class Poses {
        /** A hit can land between ticks, so the flinch is also cleared before every frame. */
        // core-bypass: Core has no frame events
        @SubscribeEvent
        public static void frame(net.neoforged.neoforge.client.event.RenderFrameEvent.Pre event) {
            com.itmecasey.arcarmor.client.ArmorEffects.steady(net.minecraft.client.Minecraft.getInstance());
        }

        /** In flight the legs hang straight; the walk cycle is for the ground. */
        // core-bypass: Core has no entity render events
        @SubscribeEvent
        public static void flying(net.neoforged.neoforge.client.event.RenderLivingEvent.Pre<?, ?, ?> event) {
            if (event.getRenderState() instanceof net.minecraft.client.renderer.entity.state.AvatarRenderState avatar
                    && com.itmecasey.arcarmor.client.ArmorEffects.thrusting(avatar.id)) {
                avatar.walkAnimationSpeed = 0;
            }
        }
    }

    @SubscribeEvent
    public static void hud(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ModContent.id("armor_hud"), (graphics, delta) -> ArmorHud.draw(graphics));
    }
}
