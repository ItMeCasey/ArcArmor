package com.itmecasey.arcarmor.client;

import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import com.itmecasey.barelycore.api.client.Canvas;
import com.itmecasey.barelycore.api.client.screen.CoreContainerScreen;
import com.itmecasey.barelycore.api.client.widget.ColorPicker;
import com.itmecasey.barelycore.api.client.widget.SlideSwitch;
import com.itmecasey.barelycore.api.client.widget.ValueSlider;
import com.itmecasey.barelycore.api.theme.Theme.Color;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

/** Settings of the worn set: what is switched on, how far and how fast, and the arc color. */
public class ArmorSettingsScreen extends CoreContainerScreen<ArmorSettingsMenu> {
    private static final int WIDTH = 176;
    private static final int HEIGHT = 190;
    private static final int LABEL = 8;
    private static final int ROW = 16;
    private static final List<String> SWITCHES = List.of("shield", "night_vision", "pushback", "flight", "magnet", "step_assist", "hud");

    public ArmorSettingsScreen(ArmorSettingsMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, WIDTH, HEIGHT);
    }

    private int value(String setting, int fallback) {
        return Worn.setting(minecraft.player, setting, fallback);
    }

    private void send(String setting, int value) {
        sendButton(ArmorSettingsMenu.button(setting, value));
    }

    private static Component name(String setting) {
        return Component.translatable("gui.arcarmor." + setting);
    }

    @Override
    protected void initWidgets() {
        int y = panelTop() + 20;
        for (String setting : SWITCHES) {
            addRenderableWidget(new SlideSwitch(panelLeft() + WIDTH - 8 - SlideSwitch.WIDTH, y,
                    () -> value(setting, 1) != 0, () -> send(setting, value(setting, 1) != 0 ? 0 : 1), name(setting)));
            y += ROW;
        }
        addRenderableWidget(new ValueSlider(panelLeft() + 98, y, 70, 1, 6,
                () -> value("pushback_radius", 6), v -> send("pushback_radius", v), name("pushback_radius")));
        y += ROW;
        addRenderableWidget(new ValueSlider(panelLeft() + 98, y, 70, 25, 100,
                () -> value("flight_speed", 100), v -> send("flight_speed", v), name("flight_speed")));
        y += ROW;
        addRenderableWidget(new ColorPicker(panelLeft() + WIDTH - 26, y,
                () -> 0xFF000000 | value("color", Worn.DEFAULT_COLOR), v -> send("color", v & 0xFFFFFF), name("color")));
    }

    @Override
    protected void drawBackground(Canvas canvas, int mouseX, int mouseY, float partialTick) {
        super.drawBackground(canvas, mouseX, mouseY, partialTick);
        int y = panelTop() + 23;
        for (String setting : SWITCHES) {
            canvas.text(name(setting), panelLeft() + LABEL, y, canvas.color(Color.TEXT));
            y += ROW;
        }
        for (String setting : List.of("pushback_radius", "flight_speed", "color")) {
            canvas.text(name(setting), panelLeft() + LABEL, y, canvas.color(Color.TEXT));
            y += ROW;
        }
    }
}
