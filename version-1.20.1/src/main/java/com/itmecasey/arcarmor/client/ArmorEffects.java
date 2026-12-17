package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import com.itmecasey.arcarmor.net.EffectPayload;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/** Draws the shield flash, the shield breaking, the pushback ring and the flight thrusters, in the wearer's arc color. */
public final class ArmorEffects {
    private static final int FULL_BRIGHT = 0xF000F0;
    /** How long a thruster keeps burning after the last message about it; the server sends one every 5 ticks. */
    private static final int THRUST_TICKS = 9;

    private record Sheet(ResourceLocation texture, int frames) {
        static Sheet of(String name, int frames) {
            return new Sheet(new ResourceLocation("arcarmor", "textures/effect/" + name + ".png"), frames);
        }
    }

    private static final Sheet HIT = Sheet.of("shield_hit", 8);
    private static final Sheet BREAK = Sheet.of("shield_break", 6);
    private static final Sheet RING = Sheet.of("pushback_ring", 10);
    private static final Sheet BOOTS = Sheet.of("thruster_boots", 8);

    private record Burst(EffectPayload payload, long start, int ticks) {
    }

    private static final List<Burst> BURSTS = new ArrayList<>();
    /** Entity id to the game time a thruster message last arrived for it. */
    private static final Map<Integer, Long> THRUSTING = new HashMap<>();

    /** Until this game time the camera does not flinch: the shield is taking fire. */
    private static long steadyUntil;

    private ArmorEffects() {
    }

    public static void tick(Minecraft minecraft) {
        steady(minecraft);
        if (minecraft.level == null) {
            return;
        }
        if (minecraft.player != null) {
            com.itmecasey.arcarmor.ChipEffects.step(minecraft.player);
        }
        // in flight the legs hang straight; the walk cycle is for the ground
        for (int id : THRUSTING.keySet()) {
            if (minecraft.level.getEntity(id) instanceof Player flyer) {
                flyer.walkAnimation.setSpeed(0);
                flyer.walkAnimation.update(0, 1);
            }
        }
    }

    public static void steady(Minecraft minecraft) {
        if (minecraft.player != null && minecraft.level != null && minecraft.level.getGameTime() < steadyUntil) {
            minecraft.player.hurtTime = 0;
        }
    }

    public static void add(EffectPayload payload) {
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        long now = level.getGameTime();
        switch (payload.kind()) {
            case EffectPayload.STEADY -> {
                var self = Minecraft.getInstance().player;
                if (self != null && self.getId() == payload.entity()) {
                    steadyUntil = now + 20;
                }
            }
            case EffectPayload.THRUST -> THRUSTING.put(payload.entity(), now);
            case EffectPayload.SHIELD_HIT -> {
                // a new hit replaces the flash already on that player, so fire does not stack them
                BURSTS.removeIf(b -> b.payload().kind() == EffectPayload.SHIELD_HIT && b.payload().entity() == payload.entity());
                BURSTS.add(new Burst(payload, now, 10));
            }
            default -> BURSTS.add(new Burst(payload, now, 16));
        }
    }

    public static void render(PoseStack poseStack, MultiBufferSource.BufferSource buffers, Vec3 camera, float partialTick) {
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
                case EffectPayload.SHIELD_HIT -> shield(poseStack, buffers, HIT, wearer, at, burst.payload().direction(), 1.7, progress, partialTick);
                case EffectPayload.SHIELD_BREAK -> shield(poseStack, buffers, BREAK, wearer, at, burst.payload().direction(), 2.3, progress, partialTick);
                case EffectPayload.PUSHBACK -> {
                    // the sheet grows the ring itself; its widest frame fills about 85% of the picture
                    double half = burst.payload().size() / 0.85;
                    quad(poseStack, buffers, RING, progress, color(wearer), at.add(0, 0.6, 0),
                            new Vec3(half, 0, 0), new Vec3(0, 0, half));
                }
                default -> { }
            }
        }
        // Arc Driller's pass only flushes its own beams
        for (Sheet sheet : List.of(HIT, BREAK, RING)) {
            buffers.endBatch(RenderType.entityTranslucentEmissive(sheet.texture()));
        }
        THRUSTING.values().removeIf(last -> now - last > THRUST_TICKS || now < last);
    }

    /** A flat pane of shield between the wearer and whatever hit them. */
    private static void shield(PoseStack poseStack, MultiBufferSource buffers, Sheet sheet, LivingEntity wearer, Vec3 at,
            Vec3 direction, double size, float progress, float partialTick) {
        Vec3 flat = new Vec3(direction.x, 0, direction.z);
        if (flat.lengthSqr() < 1.0E-4) {
            // nothing to face (a fall, a potion): in front of the wearer
            float yaw = wearer.getViewYRot(partialTick) * Mth.DEG_TO_RAD;
            flat = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        }
        Vec3 out = flat.normalize();
        Vec3 right = new Vec3(-out.z, 0, out.x).scale(size / 2);
        quad(poseStack, buffers, sheet, progress, color(wearer), at.add(out.scale(0.8)).add(0, 1.05, 0), right, new Vec3(0, -size / 2, 0));
    }

    public static boolean thrusting(int entity) {
        return THRUSTING.containsKey(entity);
    }

    /**
     * Where the flames leave each tier's pack, in model pixels on the body bone: sideways from the middle, down from the neck,
     * and out behind the back. Taken from the pack geometry in scripts/armor_models.py.
     */
    private static float[] nozzle(ArmorTier tier) {
        return switch (tier) {
            case SPARK -> new float[] {1.8F, 9.4F, 3.6F};
            case ARC -> new float[] {2.55F, 10.3F, 4.65F};
            case STORM -> new float[] {2.85F, 9.4F, 4.7F};
            case SINGULARITY -> new float[] {2.75F, 8.0F, 5.25F};
        };
    }

    /** One flame on each pack nozzle and each boot, drawn in the bone's own space so it moves with it. */
    static void thrusters(PoseStack poseStack, MultiBufferSource buffers, HumanoidModel<?> model, ItemStack chest, int color,
            float ticks) {
        if (chest.getItem() instanceof ArcArmorItem armor) {
            float[] at = nozzle(armor.tier());
            for (int side = -1; side <= 1; side += 2) {
                flame(poseStack, buffers, model.body, color, ticks, side + 1, side * at[0], at[1], at[2], 0.3, 0.72);
            }
        }
        flame(poseStack, buffers, model.rightLeg, color, ticks, 4, 0, 11.6F, 0, 0.42, 0.9);
        flame(poseStack, buffers, model.leftLeg, color, ticks, 7, 0, 11.6F, 0, 0.42, 0.9);
    }

    /**
     * A flame hanging from a point on a bone (model pixels, y down), turned about its own length to face the camera so it is
     * one flame from any side. It plays its frames and flickers in length; {@code phase} keeps neighbors out of step.
     */
    private static void flame(PoseStack poseStack, MultiBufferSource buffers, ModelPart bone, int color, float ticks,
            int phase, float x, float y, float z, double width, double length) {
        poseStack.pushPose();
        bone.translateAndRotate(poseStack);
        float progress = ((ticks + phase * 2.3F) / 8.0F) % 1.0F;
        float height = (float) (length * (1 + 0.14 * Mth.sin(ticks * 0.9F + phase) + 0.07 * Mth.sin(ticks * 2.3F + phase * 2)));
        int frame = Math.min(BOOTS.frames() - 1, (int) (progress * BOOTS.frames()));
        float u0 = frame / (float) BOOTS.frames(), u1 = (frame + 1) / (float) BOOTS.frames();
        PoseStack.Pose pose = poseStack.last();
        VertexConsumer buffer = buffers.getBuffer(RenderType.entityTranslucentEmissive(BOOTS.texture()));
        {
            Vector3f top = new Vector3f(x / 16, y / 16, z / 16);
            Vector3f camera = new Matrix4f(pose.pose()).invert().transformPosition(new Vector3f());
            Vector3f right = new Vector3f(camera.z - top.z, 0, top.x - camera.x);
            if (right.lengthSquared() < 1.0E-8F) {
                right.set(1, 0, 0);
            }
            right.normalize((float) (width / 2));
            float[][] corners = {
                    {top.x - right.x, top.y, top.z - right.z, u0, 0}, {top.x - right.x, top.y + height, top.z - right.z, u0, 1},
                    {top.x + right.x, top.y + height, top.z + right.z, u1, 1}, {top.x + right.x, top.y, top.z + right.z, u1, 0}};
            for (int i = 0; i < 4; i++) {
                float[] c = corners[i];
                vertex(pose, buffer, new Vec3(c[0], c[1], c[2]), c[3], c[4], color, -1);
            }
            for (int i = 3; i >= 0; i--) {
                float[] c = corners[i];
                vertex(pose, buffer, new Vec3(c[0], c[1], c[2]), c[3], c[4], color, -1);
            }
        }
        poseStack.popPose();
    }

    private static int color(LivingEntity wearer) {
        return 0xFF000000 | Worn.setting(wearer, "color", Worn.DEFAULT_COLOR);
    }

    /** One frame of a sheet on a rectangle around {@code center}, visible from both sides. */
    private static void quad(PoseStack poseStack, MultiBufferSource buffers, Sheet sheet, float progress, int color,
            Vec3 center, Vec3 right, Vec3 down) {
        int frame = Math.min(sheet.frames() - 1, (int) (progress * sheet.frames()));
        float u0 = frame / (float) sheet.frames(), u1 = (frame + 1) / (float) sheet.frames();
        Vec3[] corners = {center.subtract(right).subtract(down), center.subtract(right).add(down), center.add(right).add(down),
                center.add(right).subtract(down)};
        float[] us = {u0, u0, u1, u1};
        float[] vs = {0, 1, 1, 0};
        PoseStack.Pose pose = poseStack.last();
        VertexConsumer buffer = buffers.getBuffer(RenderType.entityTranslucentEmissive(sheet.texture()));
        {
            for (int i = 0; i < 4; i++) {
                vertex(pose, buffer, corners[i], us[i], vs[i], color, 1);
            }
            for (int i = 3; i >= 0; i--) {
                vertex(pose, buffer, corners[i], us[i], vs[i], color, 1);
            }
        }
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer buffer, Vec3 at, float u, float v, int color, int up) {
        buffer.vertex(pose.pose(), (float) at.x, (float) at.y, (float) at.z).color(color).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(FULL_BRIGHT).normal(pose.normal(), 0, up, 0).endVertex();
    }
}
