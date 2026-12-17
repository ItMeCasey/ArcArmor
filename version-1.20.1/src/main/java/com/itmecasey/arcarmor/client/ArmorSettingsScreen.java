package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import com.itmecasey.barelycore.api.client.Canvas;
import com.itmecasey.barelycore.api.client.screen.CoreContainerScreen;
import com.itmecasey.barelycore.api.client.widget.ColorPicker;
import com.itmecasey.barelycore.api.client.widget.SlideSwitch;
import com.itmecasey.barelycore.api.client.widget.TextButton;
import com.itmecasey.barelycore.api.client.widget.ValueSlider;
import com.itmecasey.arcarmor.net.SettingPayload;
import com.itmecasey.barelycore.api.network.BarelyCorePayloads;
import com.itmecasey.barelycore.api.theme.Theme.Color;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

/** Settings of the worn set: what is switched on, how far and how fast, and the arc color. */
public class ArmorSettingsScreen extends CoreContainerScreen<ArmorSettingsMenu> {
    private static final int WIDTH = 176;
    private static final int HEIGHT = 256;
    private static final int LABEL = 8;
    private static final int ROW = 16;
    private static final List<String> SWITCHES = List.of("shield", "night_vision", "pushback", "flight", "magnet", "step_assist", "hud");

    /** The picker's sixteen swatches as colors; it works in swatch numbers. */
    private static final int[] COLORS = {0xF9FFFE, 0xF9801D, 0xC74EBD, 0x3AB3DA, 0xFED83D, 0x80C71F, 0xF38BAA, 0x474F52,
            0x9D9D97, Worn.DEFAULT_COLOR, 0x8932B8, 0x3C44AA, 0x835432, 0x5E7C16, 0xB02E26, 0x1D1D21};

    /** Core's picker has its own cyan and a faint selection border: show ours, and turn the chosen swatch's border green. */
    @Override
    public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        Canvas canvas = Canvas.of(graphics);
        canvas.nextLayer();
        int cyanX = picker.getX() + 13, cyanY = picker.getY() + 13;
        canvas.fill(cyanX + 2, cyanY + 2, cyanX + 10, cyanY + 10, 0xFF000000 | Worn.DEFAULT_COLOR);
        int chosen = swatch();
        if (chosen >= 0) {
            int x = picker.getX() + chosen % 8 * 13, y = picker.getY() + chosen / 8 * 13;
            canvas.outline(x, y, 12, 12, 0xFF3FD35A);
        }
    }

    private ColorPicker picker;

    private int swatch() {
        int color = value("color", Worn.DEFAULT_COLOR);
        for (int i = 0; i < COLORS.length; i++) {
            if (COLORS[i] == color) {
                return i;
            }
        }
        return -1;
    }

    public ArmorSettingsScreen(ArmorSettingsMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, WIDTH, HEIGHT);
    }

    private int value(String setting, int fallback) {
        return Worn.setting(minecraft.player, setting, fallback);
    }

    private void send(String setting, int value) {
        int button = ArmorSettingsMenu.button(setting, value);
        ArmorSettingsMenu.apply(minecraft.player, button);
        BarelyCorePayloads.sendToServer(new SettingPayload(button));
    }

    private static Component name(String setting) {
        return Component.translatable("gui.arcarmor." + setting);
    }

    @Override
    protected void initWidgets() {
        int y = panelTop() + 20;
        for (String setting : SWITCHES) {
            addRenderableWidget(new SlideSwitch(panelLeft() + LABEL, y,
                    () -> value(setting, 1) != 0, () -> send(setting, value(setting, 1) != 0 ? 0 : 1), name(setting)));
            y += ROW;
        }
        addRenderableWidget(new ValueSlider(panelLeft() + 98, y, 70, 1, 6,
                () -> value("pushback_radius", 6), v -> send("pushback_radius", v), name("pushback_radius")));
        y += ROW;
        addRenderableWidget(new ValueSlider(panelLeft() + 98, y, 70, 25, 100,
                () -> value("flight_speed", 100), v -> send("flight_speed", v), name("flight_speed")));
        y += ROW;
        addRenderableWidget(new ValueSlider(panelLeft() + 98, y, 70, 1, 8,
                () -> value("magnet_range", 8), v -> send("magnet_range", v), name("magnet_range")));
        y += ROW;
        picker = addRenderableWidget(new ColorPicker(panelLeft() + LABEL, y + 14,
                this::swatch, index -> send("color", COLORS[index]), name("color")));
        addRenderableWidget(new TextButton(panelLeft() + LABEL, panelTop() + HEIGHT - 22, WIDTH - 2 * LABEL, name("move_hud"), () -> {
            minecraft.player.closeContainer();
            minecraft.setScreen(new HudMoveScreen());
        }));
    }

    @Override
    protected void drawBackground(Canvas canvas, int mouseX, int mouseY, float partialTick) {
        super.drawBackground(canvas, mouseX, mouseY, partialTick);
        // the switches draw their own names
        int y = panelTop() + 23 + SWITCHES.size() * ROW;
        for (String setting : List.of("pushback_radius", "flight_speed", "magnet_range", "color")) {
            canvas.text(name(setting), panelLeft() + LABEL, y, canvas.color(Color.TEXT));
            y += ROW;
        }
    }
}
