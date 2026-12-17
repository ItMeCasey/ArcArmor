package com.itmecasey.arcarmor.net;

import com.itmecasey.arcarmor.Menus;
import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import com.itmecasey.barelycore.api.network.BarelyCorePayload;
import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import com.itmecasey.barelycore.api.network.PayloadCodec;
import com.itmecasey.barelycore.api.network.PayloadType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/** The settings key was pressed: the server opens the settings menu. */
public record OpenSettingsPayload() implements BarelyCorePayload {
    public static final OpenSettingsPayload INSTANCE = new OpenSettingsPayload();
    public static final PayloadType<OpenSettingsPayload> TYPE = new PayloadType<>(new ResourceLocation("arcarmor", "open_settings"));
    public static final PayloadCodec<OpenSettingsPayload> CODEC = PayloadCodec.of((buf, payload) -> { }, buf -> INSTANCE);

    public static void register() {
        BarelyCorePayloads.playToServer(TYPE, CODEC, (payload, player) -> {
            if (ArmorSettingsMenu.wearsArmor(player)) {
                Menus.SETTINGS.open(player, Component.translatable("gui.arcarmor.settings"), true,
                        (menuId, inventory, who) -> new ArmorSettingsMenu(menuId, inventory));
            }
        });
    }

    @Override
    public PayloadType<OpenSettingsPayload> type() {
        return TYPE;
    }
}
