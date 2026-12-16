package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorRules;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.barelycore.api.client.Canvas;
import com.itmecasey.barelycore.api.gui.Glyph;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

/** The shield bar over the hearts and one charge meter per worn piece. */
public final class ArmorHud {
    private static final Glyph[] ICONS = {Glyph.HELMET, Glyph.SHIRT, Glyph.LEGGINGS, Glyph.BOOTS};

    private ArmorHud() {
    }

    public static void draw(GuiGraphicsExtractor graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || player.isSpectator() || !Worn.on(player, "hud")) {
            return;
        }
        Canvas canvas = Canvas.of(graphics);
        int color = 0xFF000000 | Worn.setting(player, "color", Worn.DEFAULT_COLOR);
        long spendable = 0, most = 0;
        int row = 0;
        int top = graphics.guiHeight() / 2 - 38;
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (stack.isEmpty()) {
                continue;
            }
            int energy = ArcDrillItem.energy(stack), capacity = ArcDrillItem.capacity(stack);
            spendable += ArmorRules.spendable(energy, capacity);
            most += ArmorRules.spendable(capacity, capacity);
            int y = top + row * 19;
            canvas.fill(3, y, 26, y + 17, 0xA0101016);
            canvas.glyph(ICONS[piece.ordinal()], 5, y + 1, energy > 0 ? 0xFFFFFFFF : 0xFF6A6D75);
            int filled = (int) (15L * energy / Math.max(1, capacity));
            canvas.fill(22, y + 1, 25, y + 16, 0xFF25272E);
            canvas.fill(22, y + 16 - filled, 25, y + 16, energy < capacity * ArmorRules.RESERVE ? 0xFFE8A33A : color);
            row++;
        }
        if (most > 0 && !player.isCreative()) {
            int x = graphics.guiWidth() / 2 - 91;
            int y = graphics.guiHeight() - 59;
            canvas.fill(x, y, x + 81, y + 5, 0xC0101016);
            canvas.fill(x + 1, y + 1, x + 1 + (int) (79 * spendable / most), y + 4, color);
        }
    }
}
