package com.itmecasey.arcarmor;

import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcarmor.script.ArmorApi;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

/** Answers the script API's reads from the running server. */
public final class ScriptReads implements ArmorApi.Reader {
    private final MinecraftServer server;

    ScriptReads(MinecraftServer server) {
        this.server = server;
    }

    @Override
    public Map<String, Object> worn(String name) {
        ServerPlayer player = server.getPlayerList().getPlayerByName(name);
        return player == null ? null : of(player);
    }

    public static Map<String, Object> of(ServerPlayer player) {
        Map<String, Object> out = new LinkedHashMap<>();
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (!stack.isEmpty()) {
                Map<String, Object> entry = new LinkedHashMap<>();
                entry.put("item", BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
                entry.put("energy", ArcDrillItem.energy(stack));
                entry.put("capacity", ArcDrillItem.capacity(stack));
                entry.put("augments", ((ArcArmorItem) stack.getItem()).fittedAugments(stack));
                out.put(piece.name().toLowerCase(Locale.ROOT), entry);
            }
        }
        return out;
    }
}
