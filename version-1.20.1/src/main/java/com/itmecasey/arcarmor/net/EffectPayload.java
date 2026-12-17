package com.itmecasey.arcarmor.net;

import com.itmecasey.barelycore.api.network.BarelyCorePayload;
import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import com.itmecasey.barelycore.api.network.PayloadCodec;
import com.itmecasey.barelycore.api.network.PayloadType;
import java.util.function.Consumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

/**
 * Tells nearby clients to draw an effect on a player: which one, the direction it faces (for a shield hit, toward what hit)
 * and its size in blocks (for the pushback ring, the radius).
 */
public record EffectPayload(int entity, int kind, Vec3 direction, float size) implements BarelyCorePayload {
    public static final int SHIELD_HIT = 0;
    public static final int SHIELD_BREAK = 1;
    public static final int PUSHBACK = 2;
    public static final int THRUST = 3;
    /** The shield is taking fire: nothing to draw, but the wearer's camera should not flinch. */
    public static final int STEADY = 4;
    private static final double RANGE = 64;

    public static final PayloadType<EffectPayload> TYPE = new PayloadType<>(new ResourceLocation("arcarmor", "effect"));
    public static final PayloadCodec<EffectPayload> CODEC = PayloadCodec.of((buf, payload) -> {
        buf.writeVarInt(payload.entity());
        buf.writeVarInt(payload.kind());
        buf.writeDouble(payload.direction().x);
        buf.writeDouble(payload.direction().y);
        buf.writeDouble(payload.direction().z);
        buf.writeFloat(payload.size());
    }, buf -> new EffectPayload(buf.readVarInt(), buf.readVarInt(), new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()), buf.readFloat()));

    /** Sees every effect the server sends; the self test listens here. */
    public static Consumer<EffectPayload> observer = payload -> { };

    public static void register() {
        BarelyCorePayloads.playToClient(TYPE, CODEC,
                (payload, player) -> com.itmecasey.arcarmor.client.ArmorEffects.add(payload));
    }

    public static void send(ServerPlayer player, int kind, Vec3 direction, float size) {
        EffectPayload payload = new EffectPayload(player.getId(), kind, direction, size);
        observer.accept(payload);
        for (ServerPlayer viewer : player.serverLevel().players()) {
            if (viewer.distanceToSqr(player) < RANGE * RANGE) {
                BarelyCorePayloads.sendToPlayer(viewer, payload);
            }
        }
    }

    @Override
    public PayloadType<EffectPayload> type() {
        return TYPE;
    }
}
