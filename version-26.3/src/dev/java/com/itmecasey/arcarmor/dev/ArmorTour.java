package com.itmecasey.arcarmor.dev;

import com.itmecasey.arcarmor.ArmorNames;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.Menus;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import com.itmecasey.barelycore.api.client.BarelyCoreClient;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.ChatVisiblity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.storage.LevelStorageSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A development-only camera tour: the four sets on armor stands, then worn by the player with the HUD, the settings screen
 * and the Assembly Table. Frames go to {@code run/screenshots}, then the game quits. Runs only when {@code ARCARMOR_SHOTS}
 * is set. It drives the game from inside and never touches the real mouse or keyboard.
 */
public final class ArmorTour {
    private static final Logger LOGGER = LoggerFactory.getLogger("ArcArmor");
    private static final String WORLD = "arcarmor_shots";

    private record Step(int delay, Runnable action) {
    }

    private static final Deque<Step> STEPS = new ArrayDeque<>();
    private static boolean loading;
    private static boolean planned;
    private static int idle;
    private static int wait;
    private static int ground;

    private ArmorTour() {
    }

    public static void install() {
        BarelyCoreClient.tick(minecraft -> tick());
    }

    private static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.mouseHandler.isMouseGrabbed()) {
            minecraft.mouseHandler.releaseMouse();
        }
        if (!loading) {
            createWorld(minecraft);
        } else if (!planned) {
            if (minecraft.level != null && minecraft.player != null && minecraft.gui.screen() == null && ++idle > 60) {
                planned = true;
                ground = minecraft.level.getHeight(Heightmap.Types.MOTION_BLOCKING, 0, 0);
                switch (System.getenv("ARCARMOR_SHOTS")) {
                    case "fps" -> fps();
                    case "bei", "jei", "rei" -> viewer(System.getenv("ARCARMOR_SHOTS"));
                    case "f6" -> key();
                    case "ui" -> ui();
                    case "todo" -> todo();
                    default -> plan();
                }
            }
        } else if (wait > 0) {
            wait--;
        } else {
            Step step = STEPS.poll();
            if (step != null) {
                step.action().run();
                wait = STEPS.isEmpty() ? 0 : STEPS.peek().delay();
            }
        }
    }

    private static void createWorld(Minecraft minecraft) {
        if (minecraft.gui.overlay() != null || minecraft.level != null || minecraft.gui.screen() == null || ++idle < 20) {
            return;
        }
        minecraft.options.pauseOnLostFocus = false;
        minecraft.options.chatVisibility().set(ChatVisiblity.HIDDEN);
        LevelStorageSource source = minecraft.getLevelSource();
        if (source.levelExists(WORLD)) {
            try (LevelStorageSource.LevelStorageAccess access = source.createAccess(WORLD)) {
                access.deleteLevel();
            } catch (IOException e) {
                LOGGER.warn("ARCARMOR-SHOTS could not delete the old world", e);
            }
        }
        LevelSettings settings = new LevelSettings(WORLD, GameType.CREATIVE,
                new LevelSettings.DifficultySettings(Difficulty.EASY, false, false), true, WorldDataConfiguration.DEFAULT);
        loading = true;
        idle = 0;
        minecraft.createWorldOpenFlows().createFreshLevel(WORLD, settings, new WorldOptions(0L, false, false),
                registries -> registries.lookupOrThrow(Registries.WORLD_PRESET).getOrThrow(WorldPresets.FLAT).value().createWorldDimensions(),
                new TitleScreen());
    }

    /** A full-powered piece with every chip it takes, as the item argument of a command. */
    private static String piece(ArmorTier tier, ArmorPiece piece, boolean chips) {
        String fitted = chips ? ",arcdriller:augments={" + ArmorNames.slots(tier, piece).stream()
                .filter(augment -> !augment.equals("flight") && !augment.equals("night_vision"))
                .map(augment -> augment + ":1").collect(Collectors.joining(",")) + "}" : "";
        return "arcarmor:" + ArmorNames.item(tier, piece) + "[arcdriller:energy=" + tier.capacity() + fitted + "]";
    }

    private static void stands(boolean chips) {
        String[] slots = {"armor.head", "armor.chest", "armor.legs", "armor.feet"};
        server("kill @e[type=minecraft:armor_stand]");
        for (ArmorTier tier : ArmorTier.values()) {
            double x = 0.5 - (tier.ordinal() - 1.5) * 1.9;
            String tag = tier.name().toLowerCase(Locale.ROOT);
            server("summon minecraft:armor_stand " + x + " " + ground + " 6.5 {ShowArms:1b,NoBasePlate:1b,Rotation:[180f,0f],Tags:[\"" + tag + "\"],"
                    + "Pose:{LeftArm:[0f,0f,-4f],RightArm:[0f,0f,4f]}}");
            for (ArmorPiece piece : ArmorPiece.values()) {
                server("item replace entity @e[tag=" + tag + ",limit=1] " + slots[piece.ordinal()] + " with " + piece(tier, piece, chips));
            }
        }
    }

    private static void look(double x, double height, double z, float yaw, float pitch) {
        server("tp @p " + x + " " + (ground + height) + " " + z + " " + yaw + " " + pitch);
    }

    private static int thrust;
    private static long frames;
    private static int samples;

    /** Average frames a second in flight: with the thrusters burning, without them, and without armor, twice over. */
    private static void fps() {
        BarelyCoreClient.tick(minecraft -> {
            if (thrust > 0 && minecraft.player != null && ++thrust % 5 == 0) {
                effect(3, 0);
            }
        });
        then(1, () -> {
            Minecraft minecraft = Minecraft.getInstance();
            minecraft.options.enableVsync().set(false);
            minecraft.options.framerateLimit().set(260);
            server("time set noon", "weather clear", "kill @e[type=!player]", "clear @p");
            hud(true);
            minecraft.options.setCameraType(CameraType.THIRD_PERSON_BACK);
            onServer(server -> {
                ServerPlayer player = server.getPlayerList().getPlayers().get(0);
                player.getAbilities().flying = true;
                player.setNoGravity(true);
                player.onUpdateAbilities();
            });
            server("tp @p 0.5 " + (ground + 4) + " 0.5 0 8");
        });
        then(400, () -> { });
        for (int round = 1; round <= 2; round++) {
            phase(round + " armor+thrusters", true, true);
            phase(round + " armor", true, false);
            phase(round + " no armor", false, false);
        }
        then(10, () -> {
            LOGGER.info("ARCARMOR-SHOTS done");
            Minecraft.getInstance().stop();
        });
    }

    private static void phase(String label, boolean armor, boolean thrusters) {
        then(2, () -> {
            String[] slots = {"armor.head", "armor.chest", "armor.legs", "armor.feet"};
            for (ArmorPiece piece : ArmorPiece.values()) {
                server("item replace entity @p " + slots[piece.ordinal()] + " with "
                        + (armor ? piece(ArmorTier.SINGULARITY, piece, false) : "minecraft:air"));
            }
            thrust = thrusters ? 1 : 0;
        });
        then(100, () -> {
            frames = 0;
            samples = 0;
        });
        for (int i = 0; i < 20; i++) {
            then(20, () -> {
                frames += Minecraft.getInstance().getFps();
                samples++;
            });
        }
        then(1, () -> LOGGER.info("ARCARMOR-FPS {}: {}", label, frames / samples));
    }

    /** The Assembly Table category in BEI, with this mod's recipes in it. */
    private static void viewer(String viewer) {
        then(100, () -> Minecraft.getInstance().gui.setScreen(
                new net.minecraft.client.gui.screens.inventory.InventoryScreen(Minecraft.getInstance().player)));
        then(40, () -> {
            var pages = com.itmecasey.arcdriller.compat.AssemblyPages.pages();
            long ours = pages.stream().filter(page -> page.toString().contains("arcarmor")).count();
            LOGGER.info("ARCARMOR-VIEWER-RESULT {} assembly pages, {} from arcarmor; first: {}", pages.size(), ours,
                    pages.isEmpty() ? "" : pages.get(0));
            try {
                switch (viewer) {
                    case "bei" -> Class.forName("com.itmecasey.bei.client.RecipePopup").getMethod("openType", String.class).invoke(null, "arcdriller:assembly");
                    case "jei" -> Class.forName("com.itmecasey.arcdriller.compat.jei.ArcJeiPlugin").getMethod("show").invoke(null);
                    default -> Class.forName("com.itmecasey.arcdriller.compat.rei.ArcReiPlugin").getMethod("show").invoke(null);
                }
            } catch (ReflectiveOperationException e) {
                LOGGER.error("ARCARMOR-SHOTS could not open " + viewer, e);
            }
        });
        shot(80, viewer);
        then(40, () -> {
            LOGGER.info("ARCARMOR-SHOTS done");
            Minecraft.getInstance().stop();
        });
    }

    /** Presses F6 with armor on and reports the screen that opened. */
    private static void key() {
        then(20, () -> server("item replace entity @p armor.chest with " + piece(ArmorTier.STORM, ArmorPiece.CHESTPLATE, false)));
        then(60, () -> net.minecraft.client.KeyMapping.click(com.mojang.blaze3d.platform.InputConstants.getKey("key.keyboard.f6")));
        then(60, () -> {
            var screen = Minecraft.getInstance().gui.screen();
            LOGGER.info("ARCARMOR-KEY F6 opened {}", screen == null ? "nothing" : screen.getClass().getSimpleName());
            LOGGER.info("ARCARMOR-SHOTS done");
            Minecraft.getInstance().stop();
        });
    }

    private static net.minecraft.client.gui.components.AbstractWidget widget(Class<?> type, int nth) {
        var screen = Minecraft.getInstance().gui.screen();
        for (var child : screen.children()) {
            if (type.isInstance(child) && nth-- == 0) {
                return (net.minecraft.client.gui.components.AbstractWidget) child;
            }
        }
        throw new IllegalStateException("no " + type.getSimpleName() + " on " + screen);
    }

    private static int setting(String name) {
        return com.itmecasey.arcarmor.Worn.setting(Minecraft.getInstance().player, name, -1);
    }

    private static void result(String name, boolean ok, Object detail) {
        LOGGER.info("ARCARMOR-UI {} {} ({})", ok ? "PASS" : "FAIL", name, detail);
    }

    /** Uses the settings screen like a player: drags a slider, picks a color, opens the HUD mover and drags the HUD. */
    private static void ui() {
        then(20, () -> {
            com.itmecasey.arcarmor.client.HudPosition.reset();
            server("item replace entity @p armor.chest with " + piece(ArmorTier.STORM, ArmorPiece.CHESTPLATE, false));
        });
        then(60, () -> net.minecraft.client.KeyMapping.click(com.mojang.blaze3d.platform.InputConstants.getKey("key.keyboard.f6")));
        then(40, () -> {
            var slider = widget(com.itmecasey.barelycore.api.client.widget.ValueSlider.class, 0);
            drag(Minecraft.getInstance().gui.screen(), slider.getX() + 38, slider.getY() + 6, slider.getX() + 5, slider.getY() + 6);
        });
        then(30, () -> result("slider", setting("pushback_radius") == 1, setting("pushback_radius")));
        then(5, () -> {
            var picker = widget(com.itmecasey.barelycore.api.client.widget.ColorPicker.class, 0);
            drag(Minecraft.getInstance().gui.screen(), picker.getX() + 2 * 13 + 6, picker.getY() + 6, picker.getX() + 2 * 13 + 6, picker.getY() + 6);
        });
        then(30, () -> result("color", setting("color") == 0xC74EBD, Integer.toHexString(setting("color"))));
        then(5, () -> {
            var button = widget(com.itmecasey.barelycore.api.client.widget.TextButton.class, 0);
            drag(Minecraft.getInstance().gui.screen(), button.getX() + 20, button.getY() + 6, button.getX() + 20, button.getY() + 6);
        });
        then(30, () -> {
            var screen = Minecraft.getInstance().gui.screen();
            boolean open = screen instanceof com.itmecasey.arcarmor.client.HudMoveScreen;
            result("hud_screen_opens", open, screen);
            if (open) {
                int[] at = com.itmecasey.arcarmor.client.HudPosition.at(com.itmecasey.arcarmor.client.HudPosition.Part.PIECES, screen.width, screen.height, 1);
                drag(screen, at[0] + 8, at[1] + 8, screen.width - 40, 40);
                int[] after = com.itmecasey.arcarmor.client.HudPosition.at(com.itmecasey.arcarmor.client.HudPosition.Part.PIECES, screen.width, screen.height, 1);
                result("hud_moves", after[0] > screen.width / 2, at[0] + "," + at[1] + " -> " + after[0] + "," + after[1]);
            }
        });
        then(20, () -> {
            com.itmecasey.arcarmor.client.HudPosition.reset();
            LOGGER.info("ARCARMOR-SHOTS done");
            Minecraft.getInstance().stop();
        });
    }

    private static int flying;
    private static int flinch;
    private static float lowest;

    private static void press(int button) {
        var widget = widget(com.itmecasey.barelycore.api.client.widget.TextButton.class, button);
        drag(Minecraft.getInstance().gui.screen(), widget.getX() + 20, widget.getY() + 6, widget.getX() + 20, widget.getY() + 6);
    }

    /** The settings additions, the HUD layouts, fire without a flinch, Last Stand, and pictures of the flames in flight. */
    private static void todo() {
        var pieces = com.itmecasey.arcarmor.client.HudPosition.Part.PIECES;
        var shield = com.itmecasey.arcarmor.client.HudPosition.Part.SHIELD;
        // what each frame is drawn with, not just what a tick sees
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.client.event.RenderFrameEvent.Post event) -> {
            var self = Minecraft.getInstance().player;
            if (self != null) {
                flinch = Math.max(flinch, self.hurtTime);
            }
        });
        BarelyCoreClient.tick(minecraft -> {
            if (minecraft.player == null) {
                return;
            }
            flinch = Math.max(flinch, minecraft.player.hurtTime);
            lowest = Math.min(lowest, minecraft.player.getHealth());
            if (flying > 0 && ++flying % 4 == 0) {
                minecraft.player.getAbilities().flying = true;
                effect(3, 0);
            }
        });
        then(20, () -> {
            com.itmecasey.arcarmor.client.HudPosition.reset();
            server("time set noon", "gamemode survival @p");
            String[] slots = {"armor.head", "armor.chest", "armor.legs", "armor.feet"};
            for (ArmorPiece piece : ArmorPiece.values()) {
                server("item replace entity @p " + slots[piece.ordinal()] + " with " + piece(ArmorTier.SINGULARITY, piece, false));
            }
        });
        then(60, () -> net.minecraft.client.KeyMapping.click(com.mojang.blaze3d.platform.InputConstants.getKey("key.keyboard.f6")));
        then(40, () -> {
            var slider = widget(com.itmecasey.barelycore.api.client.widget.ValueSlider.class, 2);
            drag(Minecraft.getInstance().gui.screen(), slider.getX() + 38, slider.getY() + 6, slider.getX() + 5, slider.getY() + 6);
        });
        then(30, () -> result("magnet_slider", setting("magnet_range") == 1, setting("magnet_range")));
        then(5, () -> {
            var picker = widget(com.itmecasey.barelycore.api.client.widget.ColorPicker.class, 0);
            drag(Minecraft.getInstance().gui.screen(), picker.getX() + 2 * 13 + 6, picker.getY() + 6, picker.getX() + 2 * 13 + 6, picker.getY() + 6);
        });
        then(30, () -> result("color", setting("color") == 0xC74EBD, Integer.toHexString(setting("color"))));
        shot(5, "todo_settings");
        then(5, () -> press(0));
        then(30, () -> {
            press(0);
        });
        then(10, () -> press(1));
        then(10, () -> {
            result("hud_turns", com.itmecasey.arcarmor.client.HudPosition.horizontal(pieces) && !com.itmecasey.arcarmor.client.HudPosition.horizontal(shield), "");
            var screen = Minecraft.getInstance().gui.screen();
            int[] at = com.itmecasey.arcarmor.client.HudPosition.at(pieces, screen.width, screen.height, 4);
            drag(screen, at[0] + 8, at[1] + 8, screen.width / 3, screen.height - 6);
            int[] bar = com.itmecasey.arcarmor.client.HudPosition.at(shield, screen.width, screen.height, 4);
            drag(screen, bar[0] + 2, bar[1] + 70, screen.width - 12, screen.height / 2);
        });
        shot(20, "todo_hud_edit");
        then(5, () -> press(3));
        shot(30, "todo_hud_horizontal");
        then(5, () -> {
            com.itmecasey.arcarmor.client.HudPosition.turn(pieces);
            var window = Minecraft.getInstance().getWindow();
            com.itmecasey.arcarmor.client.HudPosition.move(pieces, window.getGuiScaledWidth() - 23, 60, window.getGuiScaledWidth(), window.getGuiScaledHeight(), 4);
        });
        shot(30, "todo_hud_right");
        then(5, () -> {
            com.itmecasey.arcarmor.client.HudPosition.reset();
            server("damage @p 6 minecraft:in_fire");
        });
        then(8, () -> {
            flinch = 0;
            lowest = 20;
            server("damage @p 20 minecraft:in_fire");
        });
        then(30, () -> result("fire_no_flinch", flinch == 0 && lowest < 20,
                "hurtTime " + flinch + ", lowest health " + lowest));
        then(40, () -> onServer(server -> {
            ServerPlayer player = server.getPlayerList().getPlayers().get(0);
            ItemStack chest = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
            ((com.itmecasey.arcdriller.item.ArcTool) chest.getItem()).applyAugments(chest, java.util.Map.of("last_stand", 1), server.registryAccess());
            player.hurtServer(player.level(), player.damageSources().magic(), 10_000.0F);
        }));
        then(30, () -> {
            var player = Minecraft.getInstance().player;
            result("last_stand", player.isAlive() && player.getHealth() > 0, player.getHealth());
        });
        then(5, () -> {
            server("tp @p 0.5 " + (ground + 5) + " 0.5 0 10");
            onServer(server -> {
                ServerPlayer player = server.getPlayerList().getPlayers().get(0);
                player.getAbilities().mayfly = true;
                player.getAbilities().flying = true;
                player.setNoGravity(true);
                player.onUpdateAbilities();
            });
            flying = 1;
            hud(false);
            Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_BACK);
        });
        shot(80, "todo_flight_back");
        shot(3, "todo_flight_back_2");
        then(5, () -> Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_FRONT));
        shot(40, "todo_flight_front");
        then(20, () -> {
            LOGGER.info("ARCARMOR-SHOTS done");
            Minecraft.getInstance().stop();
        });
    }

    private static void plan() {
        then(1, () -> {
            server("time set noon", "weather clear", "kill @e[type=!player]", "clear @p");
            Minecraft.getInstance().player.getAbilities().flying = true;
            hud(false);
            stands(false);
            look(0.5, 0.3, 1.6, 0, 6);
        });
        shot(220, "01_lineup");
        then(2, () -> look(4.6, 0.6, 2.8, 38, 10));
        shot(30, "02_lineup_angle");
        for (ArmorTier tier : ArmorTier.values()) {
            double x = 0.5 - (tier.ordinal() - 1.5) * 1.9;
            then(2, () -> look(x + 1.25, 0.15, 4.45, 30, 8));
            shot(30, "03_close_" + tier.name().toLowerCase(Locale.ROOT));
        }
        then(2, () -> look(0.5, 0.6, 11.6, 180, 10));
        shot(30, "04_lineup_back");
        then(2, () -> {
            stands(true);
            look(0.5, 0.3, 1.6, 0, 6);
        });
        shot(50, "05_lineup_chips");
        then(2, () -> look(1.45 + 0.95, 0.15, 4.7, 30, 10));
        shot(30, "06_close_chips");

        // worn by the player, in the dark, with the HUD and a chosen color
        then(2, () -> {
            server("kill @e[type=minecraft:armor_stand]", "time set midnight", "gamemode survival @p", "tp @p 0.5 " + ground + " 0.5 0 5");
            String[] slots = {"armor.head", "armor.chest", "armor.legs", "armor.feet"};
            for (ArmorPiece piece : ArmorPiece.values()) {
                server("item replace entity @p " + slots[piece.ordinal()] + " with " + piece(ArmorTier.STORM, piece, true));
            }
            hud(true);
            Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_FRONT);
        });
        shot(60, "07_worn_night");
        then(2, () -> onServer(server -> {
            ServerPlayer player = server.getPlayerList().getPlayers().get(0);
            for (ArmorPiece piece : ArmorPiece.values()) {
                ItemStack stack = player.getItemBySlot(com.itmecasey.arcarmor.item.ArcArmorItem.slot(piece));
                stack.set(ModContent.SETTINGS, java.util.Map.of("color", 0xE040FF));
            }
        }));
        shot(40, "08_worn_magenta");
        then(2, () -> {
            Minecraft.getInstance().options.setCameraType(CameraType.FIRST_PERSON);
            onServer(server -> {
                ServerPlayer player = server.getPlayerList().getPlayers().get(0);
                Menus.SETTINGS.open(player, Component.translatable("gui.arcarmor.settings"), true,
                        (id, inventory, who) -> new ArmorSettingsMenu(id, inventory));
            });
        });
        shot(60, "09_settings");
        then(5, () -> onServer(server -> server.getPlayerList().getPlayers().get(0).closeContainer()));
        // the HUD dragged to the top right and the top middle, through the screen's own mouse handlers
        then(20, () -> {
            Minecraft minecraft = Minecraft.getInstance();
            com.itmecasey.arcarmor.client.HudPosition.reset();
            com.itmecasey.arcarmor.client.HudMoveScreen screen = new com.itmecasey.arcarmor.client.HudMoveScreen();
            minecraft.gui.setScreen(screen);
            int w = screen.width, h = screen.height;
            drag(screen, 10, h / 2 - 20, w - 30, 30);
            drag(screen, w / 2 - 60, h - 57, w / 2 - 20, 14);
        });
        shot(40, "11_hud_move");
        then(5, () -> Minecraft.getInstance().gui.setScreen(null));
        shot(30, "12_hud_moved");
        then(5, com.itmecasey.arcarmor.client.HudPosition::reset);
        then(20, () -> onServer(server -> {
            ServerPlayer player = server.getPlayerList().getPlayers().get(0);
            BlockPos pos = player.blockPosition().east(2);
            player.level().setBlock(pos, net.minecraft.core.registries.BuiltInRegistries.BLOCK
                    .getValue(com.itmecasey.arcdriller.ModContent.id("assembly_table")).defaultBlockState(), 3);
            com.itmecasey.arcdriller.ArcDriller.openTable(player, Component.literal("Assembly Table"), pos);
        }));
        then(40, () -> {
            if (Minecraft.getInstance().gui.screen() instanceof com.itmecasey.arcdriller.client.AssemblyTableScreen table) {
                table.show(true);
            }
            onServer(server -> {
                ServerPlayer player = server.getPlayerList().getPlayers().get(0);
                if (player.containerMenu instanceof com.itmecasey.arcdriller.menu.AssemblyTableMenu menu) {
                    ItemStack chest = new ItemStack(ModContent.item("singularity_chestplate"));
                    ((com.itmecasey.arcdriller.item.ArcTool) chest.getItem()).applyAugments(chest,
                            java.util.Map.of("protection", 3, "flight", 5, "pushback", 2, "thorns", 1), server.registryAccess());
                    menu.getSlot(0).set(chest);
                    menu.broadcastChanges();
                }
            });
        });
        shot(50, "10_assembly_table");
        then(5, () -> onServer(server -> server.getPlayerList().getPlayers().get(0).closeContainer()));
        // the effects, caught mid-animation from in front of and behind the player
        then(10, () -> {
            server("clear @p", "kill @e[type=!player]", "setblock 2 " + ground + " 0 air", "time set 13500", "tp @p 0.5 " + ground + " 0.5 0 12");
            String[] slots = {"armor.head", "armor.chest", "armor.legs", "armor.feet"};
            for (ArmorPiece piece : ArmorPiece.values()) {
                server("item replace entity @p " + slots[piece.ordinal()] + " with " + piece(ArmorTier.SINGULARITY, piece, false));
            }
            hud(false);
            Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_BACK);
        });
        then(2, () -> Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_FRONT));
        then(60, () -> effect(0, 0));
        shot(4, "13_shield_hit");
        then(40, () -> effect(1, 0));
        shot(5, "14_shield_break");
        then(40, () -> {
            Minecraft.getInstance().options.setCameraType(CameraType.THIRD_PERSON_BACK);
            server("tp @p 0.5 " + ground + " 0.5 0 55");
        });
        then(30, () -> effect(2, 4));
        shot(6, "15_pushback_ring");
        then(40, () -> server("tp @p 0.5 " + (ground + 4) + " 0.5 0 8"));
        then(2, () -> onServer(server -> {
            ServerPlayer player = server.getPlayerList().getPlayers().get(0);
            player.getAbilities().mayfly = true;
            player.getAbilities().flying = true;
            player.setNoGravity(true);
            player.onUpdateAbilities();
            Minecraft.getInstance().execute(() -> Minecraft.getInstance().player.getAbilities().flying = true);
        }));
        for (int i = 0; i < 12; i++) {
            then(4, () -> {
                Minecraft.getInstance().player.getAbilities().flying = true;
                effect(3, 0);
            });
        }
        shot(2, "16_thrusters");
        then(40, () -> {
            LOGGER.info("ARCARMOR-SHOTS done");
            Minecraft.getInstance().stop();
        });
    }

    /** Has the server send one effect for the player, as the armor would. A shield hit comes from in front. */
    private static void effect(int kind, float size) {
        onServer(server -> {
            ServerPlayer player = server.getPlayerList().getPlayers().get(0);
            com.itmecasey.arcarmor.net.EffectPayload.send(player, kind, new net.minecraft.world.phys.Vec3(0, 0, 1), size);
        });
    }

    private static void drag(net.minecraft.client.gui.screens.Screen screen, double fromX, double fromY, double toX, double toY) {
        var info = new net.minecraft.client.input.MouseButtonInfo(com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_LEFT, 0);
        screen.mouseClicked(new net.minecraft.client.input.MouseButtonEvent(fromX, fromY, info), false);
        screen.mouseDragged(new net.minecraft.client.input.MouseButtonEvent(toX, toY, info), toX - fromX, toY - fromY);
        screen.mouseReleased(new net.minecraft.client.input.MouseButtonEvent(toX, toY, info));
    }

    private static void hud(boolean visible) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.gui.hud.isHidden() == visible) {
            minecraft.gui.hud.toggle();
        }
    }

    private static void then(int delay, Runnable action) {
        STEPS.add(new Step(delay, action));
    }

    private static void shot(int delay, String name) {
        then(delay, () -> {
            Minecraft minecraft = Minecraft.getInstance();
            minecraft.gui.hud.getChat().clearMessages(false);
            Screenshot.grab(minecraft.gameDirectory, "arcarmor_" + name + ".png", minecraft.gameRenderer.mainRenderTarget(), 1,
                    message -> LOGGER.info("ARCARMOR-SHOTS saved {}", name));
        });
    }

    private static void onServer(Consumer<MinecraftServer> action) {
        MinecraftServer server = Minecraft.getInstance().getSingleplayerServer();
        if (server != null) {
            server.execute(() -> action.accept(server));
        }
    }

    private static void server(String... commands) {
        onServer(server -> {
            for (String command : commands) {
                server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), command);
            }
        });
    }
}
