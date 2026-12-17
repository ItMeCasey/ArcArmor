package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/** Draws the 3D armor on anything with a humanoid model, each box following its bone. */
public class ArmorLayer<T extends LivingEntity, M extends HumanoidModel<T>> extends RenderLayer<T, M> {
    private static final int FULL_BRIGHT = 0xF000F0;
    /** Where each bone turns, in model pixels, in {@link ArmorModels#BONES} order. */
    private static final float[][] PIVOTS = {{0, 0, 0}, {0, 0, 0}, {-5, 2, 0}, {5, 2, 0}, {-1.9F, 12, 0}, {1.9F, 12, 0}};
    /**
     * The corners of each face (front, back, +x, -x, top, bottom) as the generator lays its texture out: top left, top right,
     * bottom right, bottom left seen from outside. Each corner picks min (0) or max (1) of x, y and z.
     */
    private static final int[][][] CORNERS = {
            {{0, 1, 1}, {1, 1, 1}, {1, 0, 1}, {0, 0, 1}},
            {{1, 1, 0}, {0, 1, 0}, {0, 0, 0}, {1, 0, 0}},
            {{1, 1, 1}, {1, 1, 0}, {1, 0, 0}, {1, 0, 1}},
            {{0, 1, 0}, {0, 1, 1}, {0, 0, 1}, {0, 0, 0}},
            {{0, 1, 0}, {1, 1, 0}, {1, 1, 1}, {0, 1, 1}},
            {{0, 0, 1}, {1, 0, 1}, {1, 0, 0}, {0, 0, 0}},
    };
    private static final float[][] NORMALS = {{0, 0, -1}, {0, 0, 1}, {1, 0, 0}, {-1, 0, 0}, {0, -1, 0}, {0, 1, 0}};

    public ArmorLayer(RenderLayerParent<T, M> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffers, int light, T entity, float limbSwing, float limbSwingAmount,
            float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible()) {
            return;
        }
        ItemStack chest = entity.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack[] worn = {entity.getItemBySlot(EquipmentSlot.HEAD), chest, entity.getItemBySlot(EquipmentSlot.LEGS),
                entity.getItemBySlot(EquipmentSlot.FEET)};
        int color = Worn.DEFAULT_COLOR;
        for (ItemStack stack : worn) {
            if (stack.getItem() instanceof ArcArmorItem) {
                Integer chosen = stack.getOrDefault(ModContent.SETTINGS, Map.<String, Integer>of()).get("color");
                if (chosen != null) {
                    color = chosen;
                    break;
                }
            }
        }
        for (ItemStack stack : worn) {
            if (stack.getItem() instanceof ArcArmorItem armor) {
                piece(poseStack, buffers, light, stack, armor, color);
            }
        }
        if (entity instanceof Player && ArmorEffects.thrusting(entity.getId())) {
            ArmorEffects.thrusters(poseStack, buffers, getParentModel(), chest, 0xFF000000 | color, ageInTicks);
        }
    }

    private void piece(PoseStack poseStack, MultiBufferSource buffers, int light, ItemStack stack, ArcArmorItem armor, int color) {
        ArmorModels.Tier tier = ArmorModels.get(armor.tier());
        ArmorModels.Piece piece = tier.pieces().get(armor.piece());
        String name = armor.tier().name().toLowerCase(Locale.ROOT);
        ResourceLocation base = ModContent.id("textures/armor/" + name + ".png");
        ResourceLocation glow = ModContent.id("textures/armor/" + name + "_glow.png");
        // without power the arcs go dark
        int tint = ArcDrillItem.energy(stack) > 0 ? 0xFF000000 | color : 0xFF2A2E35;
        M model = getParentModel();
        ModelPart[] parts = {model.head, model.body, model.rightArm, model.leftArm, model.rightLeg, model.leftLeg};
        Map<String, Integer> fitted = armor.fittedAugments(stack);
        // one render type at a time: asking the buffer source for the next one ends the last
        VertexConsumer solid = buffers.getBuffer(RenderType.entityCutoutNoCull(base));
        for (int bone = 0; bone < parts.length; bone++) {
            poseStack.pushPose();
            parts[bone].translateAndRotate(poseStack);
            PoseStack.Pose pose = poseStack.last();
            int which = bone;
            emit(pose, solid, piece.boxes(), which, false, light, -1, tier.size());
            piece.chips().forEach((augment, boxes) -> {
                if (fitted.getOrDefault(augment, 0) > 0) {
                    emit(pose, solid, boxes, which, false, light, -1, tier.size());
                }
            });
            poseStack.popPose();
        }
        VertexConsumer shining = buffers.getBuffer(RenderType.entityTranslucentEmissive(glow));
        for (int bone = 0; bone < parts.length; bone++) {
            poseStack.pushPose();
            parts[bone].translateAndRotate(poseStack);
            emit(poseStack.last(), shining, piece.boxes(), bone, true, FULL_BRIGHT, tint, tier.size());
            poseStack.popPose();
        }
    }

    private static void emit(PoseStack.Pose pose, VertexConsumer buffer, List<ArmorModels.Box> boxes, int bone, boolean glow,
            int light, int color, int size) {
        float[] pivot = PIVOTS[bone];
        for (ArmorModels.Box box : boxes) {
            if (box.bone() != bone || (box.kind() == 1) != glow) {
                continue;
            }
            int shine = box.kind() == 2 ? FULL_BRIGHT : light;
            float[] b = box.box();
            for (int face = 0; face < 6; face++) {
                int[] uv = box.uv();
                float u0 = uv[face * 4] / (float) size, v0 = uv[face * 4 + 1] / (float) size;
                float u1 = (uv[face * 4] + uv[face * 4 + 2]) / (float) size, v1 = (uv[face * 4 + 1] + uv[face * 4 + 3]) / (float) size;
                float[] us = {u0, u1, u1, u0};
                float[] vs = {v0, v0, v1, v1};
                float[] n = NORMALS[face];
                // counterclockwise seen from outside
                for (int i : new int[] {0, 3, 2, 1}) {
                    int[] c = CORNERS[face][i];
                    // generator space (y up, z toward the front) to model space (y down, front at -z)
                    float x = b[c[0]] - pivot[0];
                    float y = 24.0F - b[2 + c[1]] - pivot[1];
                    float z = -b[4 + c[2]] - pivot[2];
                    buffer.addVertex(pose, x / 16.0F, y / 16.0F, z / 16.0F)
                            .setColor(color).setUv(us[i], vs[i]).setOverlay(OverlayTexture.NO_OVERLAY).setLight(shine)
                            .setNormal(pose, n[0], n[1], n[2]);
                }
            }
        }
    }
}
