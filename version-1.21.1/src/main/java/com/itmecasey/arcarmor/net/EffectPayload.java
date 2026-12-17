package com.itmecasey.arcarmor.net;

import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import java.util.function.Consumer;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
// core-bypass: the payload type is the vanilla interface; it is sent and received through BarelyCorePayloads
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

/**
 * Tells nearby clients to draw an effect on a player: which one, the direction it faces (for a shield hit, toward what hit)
 * and its size in blocks (for the pushback ring, the radius).
 */
// core-bypass: the payload type is the vanilla interface; it is sent and received through BarelyCorePayloads
public record EffectPayload(int entity, int kind, Vec3 direction, float size) implements CustomPacketPayload {
    public static final int SHIELD_HIT = 0;
    public static final int SHIELD_BREAK = 1;
    public static final int PUSHBACK = 2;
    public static final int THRUST = 3;
    /** The shield is taking fire: nothing to draw, but the wearer's camera should not flinch. */
    public static final int STEADY = 4;
    private static final double RANGE = 64;

    /** This version has no stream codec for Vec3. */
    private static final StreamCodec<RegistryFriendlyByteBuf, Vec3> VEC3 = StreamCodec.of((buf, at) -> {
        buf.writeDouble(at.x);
        buf.writeDouble(at.y);
        buf.writeDouble(at.z);
    }, buf -> new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()));

    public static final Type<EffectPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("arcarmor", "effect"));
    public static final StreamCodec<RegistryFriendlyByteBuf, EffectPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, EffectPayload::entity,
            ByteBufCodecs.VAR_INT, EffectPayload::kind,
            VEC3, EffectPayload::direction,
            ByteBufCodecs.FLOAT, EffectPayload::size,
            EffectPayload::new);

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
    public Type<EffectPayload> type() {
        return TYPE;
    }
}
