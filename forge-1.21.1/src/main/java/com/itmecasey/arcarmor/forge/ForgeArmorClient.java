package com.itmecasey.arcarmor.forge;

import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.client.ArmorEffects;
import com.itmecasey.arcarmor.client.ArmorHud;
import com.itmecasey.arcarmor.client.ArmorLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
// core-bypass: Core has no HUD layers
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
// core-bypass: Core has no entity render layers
import net.minecraftforge.client.event.EntityRenderersEvent;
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
        modBus.addListener((AddGuiOverlayLayersEvent event) -> event.getLayeredDraw()
                .add(ResourceLocation.fromNamespaceAndPath("arcarmor", "armor_hud"), (graphics, delta) -> ArmorHud.draw(graphics)));
        MinecraftForge.EVENT_BUS.addListener((TickEvent.RenderTickEvent event) -> {
            if (event.phase == TickEvent.Phase.START) {
                ArmorEffects.steady(Minecraft.getInstance());
            }
        });
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void layers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getSkins()) {
            add(event.getPlayerSkin(skin));
        }
        add(event.getEntityRenderer(EntityType.ARMOR_STAND));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void add(Object renderer) {
        if (renderer instanceof LivingEntityRenderer living) {
            living.addLayer(new ArmorLayer(living));
        }
    }
}
