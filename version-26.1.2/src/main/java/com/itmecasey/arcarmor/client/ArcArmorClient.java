package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.Menus;
import net.minecraft.resources.Identifier;
import com.itmecasey.arcarmor.net.OpenSettingsPayload;
import com.itmecasey.barelycore.api.client.BarelyCoreClient;
import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import com.mojang.blaze3d.platform.InputConstants;
// core-bypass: the vanilla object Barely Core's keyMapping() takes
import net.minecraft.client.KeyMapping;

/** The client half of {@link com.itmecasey.arcarmor.ArcArmor}. Call it on the client only. */
public final class ArcArmorClient {
    private ArcArmorClient() {
    }

    public static void init() {
        BarelyCoreClient.screen(Menus.SETTINGS, ArmorSettingsScreen::new);
        BarelyCoreClient.configScreen("arcarmor");
        BarelyCoreClient.tick(ArmorEffects::steady);
        // the effects are drawn in the same pass as Arc Driller's beams
        com.itmecasey.arcdriller.client.BeamRenderer.LAYERS.add(ArmorEffects::submit);
        // core-bypass: the vanilla object Barely Core's keyMapping() takes
        KeyMapping key = new KeyMapping("key.arcarmor.settings", InputConstants.KEY_F6, KeyMapping.Category.register(Identifier.fromNamespaceAndPath("arcarmor", "main")));
        BarelyCoreClient.keyMapping(key, minecraft -> BarelyCorePayloads.sendToServer(OpenSettingsPayload.INSTANCE));
    }
}
