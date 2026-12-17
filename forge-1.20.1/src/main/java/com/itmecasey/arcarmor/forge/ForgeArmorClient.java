package com.itmecasey.arcarmor.forge;

import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.client.ArmorEffects;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
// core-bypass: Core has no entity render layers
import net.minecraftforge.client.event.EntityRenderersEvent;
// core-bypass: Core has no HUD layers
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
// core-bypass: Core has no frame events; the events below are on Forge's buses
import net.minecraftforge.common.MinecraftForge;
// core-bypass: Core has no frame events
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/** Client-only hooks: the armor layer, the HUD and no flinch while the shield takes fire. */
public final class ForgeArmorClient {
    private ForgeArmorClient() {
    }

    public static void init() {
        ArcArmorClient.init();
        var modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(ForgeArmorClient::layers);
        // core-bypass: Core has no HUD layers
        modBus.addListener((RegisterGuiOverlaysEvent event) -> event.registerAboveAll("armor_hud",
                (gui, graphics, partialTick, width, height) -> ArmorHud.draw(graphics)));
        MinecraftForge.EVENT_BUS.addListener((TickEvent.RenderTickEvent event) -> {
            if (event.phase == TickEvent.Phase.START) {
                ArmorEffects.steady(Minecraft.getInstance());
            }
        });
    }

    private static void layers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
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
}
