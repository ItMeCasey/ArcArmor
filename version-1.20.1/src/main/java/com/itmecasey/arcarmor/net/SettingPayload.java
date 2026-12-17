package com.itmecasey.arcarmor.net;

import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import com.itmecasey.barelycore.api.network.BarelyCorePayload;
import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import com.itmecasey.barelycore.api.network.PayloadCodec;
import com.itmecasey.barelycore.api.network.PayloadType;
import net.minecraft.resources.ResourceLocation;

/**
 * A button of the settings screen was used. This version's vanilla menu button message carries one byte, and a setting
 * with its value needs more.
 */
public record SettingPayload(int button) implements BarelyCorePayload {
    public static final PayloadType<SettingPayload> TYPE = new PayloadType<>(new ResourceLocation("arcarmor", "setting"));
    public static final PayloadCodec<SettingPayload> CODEC = PayloadCodec.of(
            (buf, payload) -> buf.writeInt(payload.button()), buf -> new SettingPayload(buf.readInt()));

    public static void register() {
        BarelyCorePayloads.playToServer(TYPE, CODEC, (payload, player) -> {
            if (player.containerMenu instanceof ArmorSettingsMenu menu && menu.stillValid(player)) {
                menu.clickMenuButton(player, payload.button());
            }
        });
    }

    @Override
    public PayloadType<SettingPayload> type() {
        return TYPE;
    }
}
