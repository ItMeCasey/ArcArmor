package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.net.EffectPayload;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** Draws the shield flash, the shield breaking, the pushback ring and the flight thrusters, in the wearer's arc color. */
public final class ArmorEffects {
    private static final int FULL_BRIGHT = 0xF000F0;
    /** How long a thruster keeps burning after the last message about it; the server sends one every 5 ticks. */
    private static final int THRUST_TICKS = 9;

    private record Sheet(Identifier texture, int frames) {
        static Sheet of(String name, int frames) {
            return new Sheet(Identifier.fromNamespaceAndPath("arcarmor", "textures/effect/" + name + ".png"), frames);
        }
    }

    private static final Sheet HIT = Sheet.of("shield_hit", 8);
    private static final Sheet BREAK = Sheet.of("shield_break", 6);
    private static final Sheet RING = Sheet.of("pushback_ring", 10);
    private static final Sheet BOOTS = Sheet.of("thruster_boots", 8);
    private static final Sheet BACK = Sheet.of("thruster_back", 8);

    private record Burst(EffectPayload payload, long start, int ticks) {
    }

    private static final List<Burst> BURSTS = new ArrayList<>();
    /** Entity id to the game time a thruster message last arrived for it. */
    private static final Map<Integer, Long> THRUSTING = new HashMap<>();

    private ArmorEffects() {
    }

    public static void add(EffectPayload payload) {
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        long now = level.getGameTime();
        switch (payload.kind()) {
            case EffectPayload.THRUST -> THRUSTING.put(payload.entity(), now);
            case EffectPayload.SHIELD_HIT -> {
                // a new hit replaces the flash already on that player, so fire does not stack them
                BURSTS.removeIf(b -> b.payload().kind() == EffectPayload.SHIELD_HIT && b.payload().entity() == payload.entity());
                BURSTS.add(new Burst(payload, now, 10));
            }
            default -> BURSTS.add(new Burst(payload, now, 16));
        }
    }

    public static void submit(PoseStack poseStack, SubmitNodeCollector collector, Vec3 camera, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            BURSTS.clear();
            THRUSTING.clear();
            return;
        }
        long now = minecraft.level.getGameTime();
        BURSTS.removeIf(b -> now - b.start() >= b.ticks() || now < b.start());
        for (Burst burst : BURSTS) {
            Entity entity = minecraft.level.getEntity(burst.payload().entity());
            if (!(entity instanceof LivingEntity wearer)) {
                continue;
            }
            float progress = Mth.clamp((now - burst.start() + partialTick) / burst.ticks(), 0, 0.999F);
            Vec3 at = wearer.getPosition(partialTick).subtract(camera);
            switch (burst.payload().kind()) {
                case EffectPayload.SHIELD_HIT -> shield(poseStack, collector, HIT, wearer, at, burst.payload().direction(), 1.7, progress, partialTick);
                case EffectPayload.SHIELD_BREAK -> shield(poseStack, collector, BREAK, wearer, at, burst.payload().direction(), 2.3, progress, partialTick);
                case EffectPayload.PUSHBACK -> {
                    // the sheet grows the ring itself; its widest frame fills about 85% of the picture
                    double half = burst.payload().size() / 0.85;
                    quad(poseStack, collector, RING, progress, color(wearer), at.add(0, 0.6, 0),
                            new Vec3(half, 0, 0), new Vec3(0, 0, half));
                }
                default -> { }
            }
        }
        THRUSTING.values().removeIf(last -> now - last > THRUST_TICKS || now < last);
        for (int id : THRUSTING.keySet()) {
            if (minecraft.level.getEntity(id) instanceof LivingEntity wearer
                    && !(wearer == minecraft.player && minecraft.options.getCameraType().isFirstPerson())) {
                thrusters(poseStack, collector, wearer, camera, partialTick, now);
            }
        }
    }

    /** A flat pane of shield between the wearer and whatever hit them. */
    private static void shield(PoseStack poseStack, SubmitNodeCollector collector, Sheet sheet, LivingEntity wearer, Vec3 at,
            Vec3 direction, double size, float progress, float partialTick) {
        Vec3 flat = new Vec3(direction.x, 0, direction.z);
        if (flat.lengthSqr() < 1.0E-4) {
            // nothing to face (a fall, a potion): in front of the wearer
            float yaw = wearer.getViewYRot(partialTick) * Mth.DEG_TO_RAD;
            flat = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        }
        Vec3 out = flat.normalize();
        Vec3 right = new Vec3(-out.z, 0, out.x).scale(size / 2);
        quad(poseStack, collector, sheet, progress, color(wearer), at.add(out.scale(0.8)).add(0, 1.05, 0), right, new Vec3(0, -size / 2, 0));
    }

    private static void thrusters(PoseStack poseStack, SubmitNodeCollector collector, LivingEntity wearer, Vec3 camera,
            float partialTick, long now) {
        float yaw = Mth.rotLerp(partialTick, wearer.yBodyRotO, wearer.yBodyRot) * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        Vec3 side = new Vec3(-forward.z, 0, forward.x);
        Vec3 feet = wearer.getPosition(partialTick);
        int color = color(wearer);
        float loop = ((now + partialTick) / 16.0F) % 1.0F;
        for (int foot = -1; foot <= 1; foot += 2) {
            Vec3 top = feet.add(side.scale(foot * 0.15)).add(0, 0.06, 0);
            float offset = (loop + (foot < 0 ? 0.0F : 0.375F)) % 1.0F;
            upright(poseStack, collector, BOOTS, offset, color, top, camera, 0.55, 0.95);
        }
        upright(poseStack, collector, BACK, loop, color, feet.add(forward.scale(-0.42)).add(0, 1.02, 0), camera, 0.78, 0.82);
    }

    /** A picture hanging down from {@code top}, turned about the vertical to face the camera. */
    private static void upright(PoseStack poseStack, SubmitNodeCollector collector, Sheet sheet, float progress, int color,
            Vec3 top, Vec3 camera, double width, double height) {
        Vec3 toward = new Vec3(camera.x - top.x, 0, camera.z - top.z);
        toward = toward.lengthSqr() < 1.0E-6 ? new Vec3(0, 0, 1) : toward.normalize();
        Vec3 right = new Vec3(toward.z, 0, -toward.x).scale(width / 2);
        quad(poseStack, collector, sheet, progress, color, top.subtract(camera).add(0, -height / 2, 0), right, new Vec3(0, -height / 2, 0));
    }

    private static int color(LivingEntity wearer) {
        return 0xFF000000 | Worn.setting(wearer, "color", Worn.DEFAULT_COLOR);
    }

    /** One frame of a sheet on a rectangle around {@code center}, visible from both sides. */
    private static void quad(PoseStack poseStack, SubmitNodeCollector collector, Sheet sheet, float progress, int color,
            Vec3 center, Vec3 right, Vec3 down) {
        int frame = Math.min(sheet.frames() - 1, (int) (progress * sheet.frames()));
        float u0 = frame / (float) sheet.frames(), u1 = (frame + 1) / (float) sheet.frames();
        Vec3[] corners = {center.subtract(right).subtract(down), center.subtract(right).add(down), center.add(right).add(down),
                center.add(right).subtract(down)};
        float[] us = {u0, u0, u1, u1};
        float[] vs = {0, 1, 1, 0};
        collector.submitCustomGeometry(poseStack, RenderTypes.eyes(sheet.texture()), (pose, buffer) -> {
            for (int i = 0; i < 4; i++) {
                vertex(pose, buffer, corners[i], us[i], vs[i], color);
            }
            for (int i = 3; i >= 0; i--) {
                vertex(pose, buffer, corners[i], us[i], vs[i], color);
            }
        });
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer buffer, Vec3 at, float u, float v, int color) {
        buffer.addVertex(pose, (float) at.x, (float) at.y, (float) at.z).setColor(color).setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(FULL_BRIGHT).setNormal(pose, 0, 1, 0);
    }
}
