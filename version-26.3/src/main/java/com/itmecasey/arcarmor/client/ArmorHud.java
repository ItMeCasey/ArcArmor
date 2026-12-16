package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorRules;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.barelycore.api.client.Canvas;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

/** The shield bar over the hearts and one charge meter per worn piece. */
public final class ArmorHud {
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
        int pieces = 0;
        for (ArmorPiece piece : ArmorPiece.values()) {
            pieces += Worn.stack(player, piece).isEmpty() ? 0 : 1;
        }
        int[] at = HudPosition.at(HudPosition.Part.PIECES, graphics.guiWidth(), graphics.guiHeight(), pieces);
        int left = at[0], top = at[1];
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (stack.isEmpty()) {
                continue;
            }
            int energy = ArcDrillItem.energy(stack), capacity = ArcDrillItem.capacity(stack);
            spendable += ArmorRules.spendable(energy, capacity);
            most += ArmorRules.spendable(capacity, capacity);
            int y = top + row * 19;
            canvas.fill(left, y, left + 23, y + 17, 0xA0101016);
            canvas.fakeItem(stack, left + 1, y);
            if (energy <= 0) {
                // a dead piece is shaded out
                canvas.nextLayer();
                canvas.fill(left + 1, y, left + 17, y + 16, 0x90101016);
            }
            int filled = (int) (15L * energy / Math.max(1, capacity));
            canvas.fill(left + 19, y + 1, left + 22, y + 16, 0xFF25272E);
            canvas.fill(left + 19, y + 16 - filled, left + 22, y + 16, energy < capacity * ArmorRules.RESERVE ? 0xFFE8A33A : color);
            row++;
        }
        if (most > 0 && (!player.isCreative() || minecraft.gui.screen() instanceof HudMoveScreen)) {
            int[] bar = HudPosition.at(HudPosition.Part.SHIELD, graphics.guiWidth(), graphics.guiHeight(), pieces);
            int x = bar[0], y = bar[1];
            canvas.fill(x, y, x + 81, y + 5, 0xC0101016);
            canvas.fill(x + 1, y + 1, x + 1 + (int) (79 * spendable / most), y + 4, color);
        }
    }
}
