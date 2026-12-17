package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorRules;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.barelycore.api.client.Canvas;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/** The shield bar over the hearts and one charge meter per worn piece. */
public final class ArmorHud {
    private ArmorHud() {
    }

    public static void draw(GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || player.isSpectator() || !Worn.on(player, "hud")
                || (minecraft.options.hideGui && !(minecraft.screen instanceof HudMoveScreen))) {
            return;
        }
        Canvas canvas = Canvas.of(graphics);
        int color = 0xFF000000 | Worn.setting(player, "color", Worn.DEFAULT_COLOR);
        long spendable = 0, most = 0;
        int row = 0;
        int pieces = 0;
        for (ArmorPiece piece : ArmorPiece.values()) {
            pieces += Worn.stack(player, piece).isEmpty() ? 0 : 1;
        }
        int[] at = HudPosition.at(HudPosition.Part.PIECES, graphics.guiWidth(), graphics.guiHeight(), pieces);
        int left = at[0], top = at[1];
        var part = HudPosition.Part.PIECES;
        boolean across = HudPosition.horizontal(part);
        // the meters sit on the side of the icons that faces the middle of the screen
        boolean before = across ? top + HudPosition.height(part, pieces) / 2 > graphics.guiHeight() / 2
                : left + HudPosition.width(part, pieces) / 2 > graphics.guiWidth() / 2;
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (stack.isEmpty()) {
                continue;
            }
            int energy = ArcDrillItem.energy(stack), capacity = ArcDrillItem.capacity(stack);
            spendable += ArmorRules.spendable(energy, capacity);
            most += ArmorRules.spendable(capacity, capacity);
            int meter = energy < capacity * ArmorRules.RESERVE ? 0xFFE8A33A : color;
            int filled = (int) (15L * energy / Math.max(1, capacity));
            int iconX, iconY;
            if (across) {
                int x = left + row * 19;
                iconX = x;
                iconY = before ? top + 6 : top;
                int y = before ? top + 1 : top + 18;
                canvas.fill(x, top, x + 17, top + 22, 0xA0101016);
                canvas.fill(x + 1, y, x + 16, y + 3, 0xFF25272E);
                canvas.fill(x + 1, y, x + 1 + filled, y + 3, meter);
            } else {
                int y = top + row * 19;
                iconX = before ? left + 6 : left + 1;
                iconY = y;
                int x = before ? left + 1 : left + 19;
                canvas.fill(left, y, left + 23, y + 17, 0xA0101016);
                canvas.fill(x, y + 1, x + 3, y + 16, 0xFF25272E);
                canvas.fill(x, y + 16 - filled, x + 3, y + 16, meter);
            }
            canvas.fakeItem(stack, iconX, iconY);
            if (energy <= 0) {
                // a dead piece is shaded out
                canvas.nextLayer();
                canvas.fill(iconX, iconY, iconX + 16, iconY + 16, 0x90101016);
            }
            row++;
        }
        if (most > 0 && (!player.isCreative() || minecraft.screen instanceof HudMoveScreen)) {
            int[] bar = HudPosition.at(HudPosition.Part.SHIELD, graphics.guiWidth(), graphics.guiHeight(), pieces);
            int x = bar[0], y = bar[1];
            int length = (int) (79 * spendable / most);
            if (HudPosition.horizontal(HudPosition.Part.SHIELD)) {
                canvas.fill(x, y, x + 81, y + 5, 0xC0101016);
                canvas.fill(x + 1, y + 1, x + 1 + length, y + 4, color);
            } else {
                canvas.fill(x, y, x + 5, y + 81, 0xC0101016);
                canvas.fill(x + 1, y + 80 - length, x + 4, y + 80, color);
            }
        }
        // closes the layers opened for dead pieces
        canvas.finish();
    }
}
