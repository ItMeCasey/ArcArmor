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
                plan();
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
        var info = new net.minecraft.client.input.MouseButtonInfo(0, 0);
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
