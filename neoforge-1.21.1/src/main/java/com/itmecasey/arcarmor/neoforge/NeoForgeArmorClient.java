package com.itmecasey.arcarmor.neoforge;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.client.ArmorEffects;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
// core-bypass: Core has no frame events
import net.neoforged.neoforge.client.event.RenderFrameEvent;
// core-bypass: Core has no entity render layers
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
// core-bypass: Core has no HUD layers
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/** Client-only hooks: the armor layer on players and armor stands, and the HUD. Never loaded on a dedicated server. */
@EventBusSubscriber(modid = ArcArmor.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class NeoForgeArmorClient {
    private NeoForgeArmorClient() {
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getSkins()) {
            add(event.getSkin(skin));
        }
        add(event.getRenderer(EntityType.ARMOR_STAND));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void add(Object renderer) {
        if (renderer instanceof LivingEntityRenderer living) {
            living.addLayer(new ArmorLayer(living));
        }
    }

    @SubscribeEvent
    public static void hud(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ModContent.id("armor_hud"), (graphics, delta) -> ArmorHud.draw(graphics));
    }

    @EventBusSubscriber(modid = ArcArmor.MODID, value = Dist.CLIENT)
    public static final class Frames {
        /** A hit can land between ticks, so the flinch is also cleared before every frame. */
        // core-bypass: Core has no frame events
        @SubscribeEvent
        public static void frame(RenderFrameEvent.Pre event) {
            ArmorEffects.steady(Minecraft.getInstance());
        }
    }
}
