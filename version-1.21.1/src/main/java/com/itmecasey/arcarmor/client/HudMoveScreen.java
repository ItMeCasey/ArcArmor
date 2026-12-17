package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.client.HudPosition.Part;
import com.itmecasey.barelycore.api.client.Canvas;
import com.itmecasey.barelycore.api.client.screen.CoreScreen;
import com.itmecasey.barelycore.api.client.widget.TextButton;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/** Drag the worn pieces and the shield bar to where they should sit. */
public class HudMoveScreen extends CoreScreen {
    private Part held;
    private int grabX;
    private int grabY;

    public HudMoveScreen() {
        super(Component.translatable("gui.arcarmor.move_hud"), 120, 104);
    }

    @Override
    protected void initWidgets() {
        int y = panelTop() + 22;
        for (Part part : Part.values()) {
            String key = "gui.arcarmor." + (part == Part.PIECES ? "armor_" : "shield_") + (HudPosition.horizontal(part) ? "horizontal" : "vertical");
            addRenderableWidget(new TextButton(panelLeft() + 4, y, 112, Component.translatable(key), () -> {
                HudPosition.turn(part);
                rebuildWidgets();
            }));
            y += 20;
        }
        addRenderableWidget(new TextButton(panelLeft() + 4, y, 112, Component.translatable("gui.arcarmor.reset"), () -> {
            HudPosition.reset();
            rebuildWidgets();
        }));
        addRenderableWidget(new TextButton(panelLeft() + 4, y + 20, 112, Component.translatable("gui.arcarmor.done"), this::onClose));
    }

    private int pieces() {
        int count = 0;
        for (ArmorPiece piece : ArmorPiece.values()) {
            if (minecraft.player != null && !Worn.stack(minecraft.player, piece).isEmpty()) {
                count++;
            }
        }
        return count;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_LEFT) {
            for (Part part : Part.values()) {
                int[] at = HudPosition.at(part, width, height, pieces());
                // the shield bar is thin, so it is grabbed a little outside its edges
                int pad = part == Part.SHIELD ? 4 : 1;
                if (mouseX >= at[0] - pad && mouseX < at[0] + HudPosition.width(part, pieces()) + pad
                        && mouseY >= at[1] - pad && mouseY < at[1] + HudPosition.height(part, pieces()) + pad) {
                    held = part;
                    grabX = (int) mouseX - at[0];
                    grabY = (int) mouseY - at[1];
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dx, double dy) {
        if (held != null) {
            HudPosition.move(held, (int) mouseX - grabX, (int) mouseY - grabY, width, height, pieces());
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dx, dy);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (held != null) {
            held = null;
            HudPosition.save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void onClose() {
        HudPosition.save();
        super.onClose();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        // drawn again on top of the screen's dimming, each part in a frame
        Canvas canvas = Canvas.of(graphics);
        canvas.nextLayer();
        ArmorHud.draw(graphics);
        for (Part part : Part.values()) {
            int[] at = HudPosition.at(part, width, height, pieces());
            canvas.outline(at[0] - 2, at[1] - 2, HudPosition.width(part, pieces()) + 4, HudPosition.height(part, pieces()) + 4, 0xFFFFFFFF);
        }
        canvas.finish();
    }
}
