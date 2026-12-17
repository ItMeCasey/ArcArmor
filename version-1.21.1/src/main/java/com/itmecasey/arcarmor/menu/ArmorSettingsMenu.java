package com.itmecasey.arcarmor.menu;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.Menus;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.Worn;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/** The settings of the worn set. Every change arrives as a button number and is written to each worn piece. */
public class ArmorSettingsMenu extends AbstractContainerMenu {
    public static final List<String> SETTINGS = List.of("shield", "night_vision", "pushback", "flight", "magnet",
            "step_assist", "hud", "pushback_radius", "flight_speed", "color", "magnet_range");
    private static final int SHIFT = 24;

    public ArmorSettingsMenu(int id, Inventory inventory) {
        super(Menus.SETTINGS.type(), id);
        // on this version the client drops updates to the inventory menu's armor slots while another menu is open, so the
        // worn pieces are slots of this menu too, never shown or touched: without them the screen never sees what it changed
        for (int slot = 36; slot < 40; slot++) {
            addSlot(new Slot(inventory, slot, -9999, -9999) {
                @Override
                public boolean isActive() {
                    return false;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }

                @Override
                public boolean mayPickup(Player player) {
                    return false;
                }
            });
        }
    }

    public static boolean wearsArmor(Player player) {
        for (ArmorPiece piece : ArmorPiece.values()) {
            if (!Worn.stack(player, piece).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static int button(String setting, int value) {
        return SETTINGS.indexOf(setting) << SHIFT | value & 0xFFFFFF;
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        int what = id >>> SHIFT;
        if (what >= SETTINGS.size()) {
            return false;
        }
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (!stack.isEmpty()) {
                Map<String, Integer> next = new HashMap<>(stack.getOrDefault(ModContent.SETTINGS, Map.of()));
                next.put(SETTINGS.get(what), id & 0xFFFFFF);
                stack.set(ModContent.SETTINGS, Map.copyOf(next));
            }
        }
        broadcastChanges();
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return wearsArmor(player);
    }
}
