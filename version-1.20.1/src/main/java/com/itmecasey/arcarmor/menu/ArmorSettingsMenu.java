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
import net.minecraft.world.item.ItemStack;

/** The settings of the worn set. Every change arrives as a button number (in SettingPayload: this version's own button message
 * carries one byte) and is written to each worn piece. */
public class ArmorSettingsMenu extends AbstractContainerMenu {
    public static final List<String> SETTINGS = List.of("shield", "night_vision", "pushback", "flight", "magnet",
            "step_assist", "hud", "pushback_radius", "flight_speed", "color", "magnet_range");
    private static final int SHIFT = 24;

    public ArmorSettingsMenu(int id, Inventory inventory) {
        super(Menus.SETTINGS.type(), id);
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
        if (!apply(player, id)) {
            return false;
        }
        // only the open menu is synced each tick, and the armor is in the inventory menu: without this the screen never
        // sees what it just changed
        player.inventoryMenu.broadcastChanges();
        return true;
    }

    /**
     * Writes one change to the worn pieces. The screen calls it on the client too: this version drops inventory updates
     * that arrive while another menu is open, so the client would not see its own change.
     */
    public static boolean apply(Player player, int id) {
        int what = id >>> SHIFT;
        if (what >= SETTINGS.size()) {
            return false;
        }
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = Worn.stack(player, piece);
            if (!stack.isEmpty()) {
                Map<String, Integer> next = new HashMap<>(ModContent.SETTINGS.getOrDefault(stack, Map.of()));
                next.put(SETTINGS.get(what), id & 0xFFFFFF);
                ModContent.SETTINGS.set(stack, Map.copyOf(next));
            }
        }
        return true;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        // whatever changed on the armor while the screen was open was not taken by the client
        if (!player.level().isClientSide()) {
            player.inventoryMenu.sendAllDataToRemote();
        }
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
