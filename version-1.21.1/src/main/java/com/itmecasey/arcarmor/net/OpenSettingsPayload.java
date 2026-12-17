package com.itmecasey.arcarmor.net;

import com.itmecasey.arcarmor.Menus;
import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
// core-bypass: the payload type is the vanilla interface; it is sent and received through BarelyCorePayloads
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** The settings key was pressed: the server opens the settings menu. */
// core-bypass: the payload type is the vanilla interface; it is sent and received through BarelyCorePayloads
public record OpenSettingsPayload() implements CustomPacketPayload {
    public static final OpenSettingsPayload INSTANCE = new OpenSettingsPayload();
    public static final Type<OpenSettingsPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("arcarmor", "open_settings"));
    public static final StreamCodec<RegistryFriendlyByteBuf, OpenSettingsPayload> CODEC = StreamCodec.unit(INSTANCE);

    public static void register() {
        BarelyCorePayloads.playToServer(TYPE, CODEC, (payload, player) -> {
            if (ArmorSettingsMenu.wearsArmor(player)) {
                Menus.SETTINGS.open(player, Component.translatable("gui.arcarmor.settings"), true,
                        (menuId, inventory, who) -> new ArmorSettingsMenu(menuId, inventory));
            }
        });
    }

    @Override
    public Type<OpenSettingsPayload> type() {
        return TYPE;
    }
}
