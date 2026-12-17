package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.client.HudPosition.Part;
import com.itmecasey.barelycore.api.client.Canvas;
import com.itmecasey.barelycore.api.client.screen.CoreScreen;
import com.itmecasey.barelycore.api.client.widget.TextButton;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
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
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_LEFT) {
            for (Part part : Part.values()) {
                int[] at = HudPosition.at(part, width, height, pieces());
                // the shield bar is thin, so it is grabbed a little outside its edges
                int pad = part == Part.SHIELD ? 4 : 1;
                if (event.x() >= at[0] - pad && event.x() < at[0] + HudPosition.width(part, pieces()) + pad
                        && event.y() >= at[1] - pad && event.y() < at[1] + HudPosition.height(part, pieces()) + pad) {
                    held = part;
                    grabX = (int) event.x() - at[0];
                    grabY = (int) event.y() - at[1];
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        if (held != null) {
            HudPosition.move(held, (int) event.x() - grabX, (int) event.y() - grabY, width, height, pieces());
            return true;
        }
        return super.mouseDragged(event, dx, dy);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (held != null) {
            held = null;
            HudPosition.save();
            return true;
        }
        return super.mouseReleased(event);
    }

    @Override
    public void onClose() {
        HudPosition.save();
        super.onClose();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        // drawn again on top of the screen's dimming, each part in a frame
        Canvas canvas = Canvas.of(graphics);
        canvas.nextLayer();
        ArmorHud.draw(graphics);
        for (Part part : Part.values()) {
            int[] at = HudPosition.at(part, width, height, pieces());
            canvas.outline(at[0] - 2, at[1] - 2, HudPosition.width(part, pieces()) + 4, HudPosition.height(part, pieces()) + 4, 0xFFFFFFFF);
        }
    }
}
