package com.itmecasey.arcarmor.dev;

import com.itmecasey.arcarmor.ArmorNames;
import com.itmecasey.arcarmor.ArmorNumbers;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.Worn;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.arcdriller.item.ArcTool;
import com.itmecasey.barelycore.api.client.BarelyCoreClient;
import com.itmecasey.barelycore.api.event.BarelyCoreEvents;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.zombie.Husk;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.phys.AABB;

/**
 * A development-only world for trying the armor by hand, made fresh each time when {@code ARCARMOR_SHOWCASE} is set. With
 * {@code ARCARMOR_SHOTS=showcase} it photographs the stations and closes the game.
 */
public final class Showcase {
    private static final String WORLD = "arcarmor_showcase";
    private static boolean loading;
    private static boolean requested;
    private static volatile boolean built;
    private static int idle;
    private static int shotTicks;
    private static int ground;
    private static int ticks;

    /** Players standing on the Last Stand square: the blow lands once, when they step on. */
    private static final java.util.Set<java.util.UUID> ON_SQUARE = new java.util.HashSet<>();

    private Showcase() {
    }

    private static boolean shooting() {
        return "showcase".equals(System.getenv("ARCARMOR_SHOTS"));
    }

    public static void install() {
        BarelyCoreClient.tick(minecraft -> tick());
        BarelyCoreEvents.serverTick(Showcase::keep);
    }

    private static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (!loading) {
            create(minecraft);
        } else if (!requested && minecraft.level != null && minecraft.player != null && ++idle > 40) {
            requested = true;
            MinecraftServer server = minecraft.getSingleplayerServer();
            server.execute(() -> build(server));
        } else if (built && shooting()) {
            shots(minecraft);
        }
    }

    private static void create(Minecraft minecraft) {
        if (minecraft.getOverlay() != null || minecraft.level != null || minecraft.screen == null || ++idle < 20) {
            return;
        }
        if (shooting()) {
            minecraft.options.pauseOnLostFocus = false;
        }
        LevelStorageSource source = minecraft.getLevelSource();
        if (source.levelExists(WORLD)) {
            try (LevelStorageSource.LevelStorageAccess access = source.createAccess(WORLD)) {
                access.deleteLevel();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        LevelSettings settings = new LevelSettings(WORLD, GameType.SURVIVAL,
                new LevelSettings.DifficultySettings(Difficulty.NORMAL, false, false), true, WorldDataConfiguration.DEFAULT);
        loading = true;
        idle = 0;
        minecraft.createWorldOpenFlows().createFreshLevel(WORLD, settings, new WorldOptions(0L, false, false),
                registries -> registries.lookupOrThrow(Registries.WORLD_PRESET).getOrThrow(WorldPresets.FLAT).value().createWorldDimensions(),
                new TitleScreen());
    }

    private static void command(MinecraftServer server, String command) {
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), command);
    }

    private static ItemStack piece(ArmorTier tier, ArmorPiece piece) {
        ItemStack stack = new ItemStack(ModContent.item(ArmorNames.item(tier, piece)));
        Map<String, Integer> chips = new HashMap<>();
        for (String augment : ArmorNames.slots(tier, piece)) {
            chips.put(augment, tier.maxChipLevel);
        }
        ((ArcTool) stack.getItem()).applyAugments(stack, chips, null);
        ArcDrillItem.setEnergy(stack, ((ArcTool) stack.getItem()).toolCapacity(stack));
        return stack;
    }

    private static void label(ServerLevel level, String text, double x, double height, double z) {
        ArmorStand label = net.minecraft.world.entity.EntityType.ARMOR_STAND.create(level, EntitySpawnReason.TRIGGERED);
        label.setPos(x, ground + height, z);
        label.setInvisible(true);
        label.setNoGravity(true);
        label.setCustomName(Component.literal(text));
        label.setCustomNameVisible(true);
        level.addFreshEntity(label);
    }

    private static void pad(ServerLevel level, int x1, int z1, int x2, int z2, Block block) {
        for (BlockPos at : BlockPos.betweenClosed(new BlockPos(x1, ground - 1, z1), new BlockPos(x2, ground - 1, z2))) {
            level.setBlock(at, block.defaultBlockState(), 2);
        }
    }

    private static Container chest(ServerLevel level, BlockPos pos) {
        level.setBlock(pos, Blocks.CHEST.defaultBlockState(), 3);
        return (Container) level.getBlockEntity(pos);
    }

    private static final BlockPos PUSHBACK = new BlockPos(-22, 0, 22);
    private static final BlockPos LAST_STAND = new BlockPos(22, 0, 22);

    private static void build(MinecraftServer server) {
        ServerLevel level = server.overworld();
        ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, 0, 0);
        // so Last Stand can be tried again without waiting five minutes
        ArmorNumbers.install("abilities.lastStandCooldownSeconds", () -> 10);
        command(server, "gamerule send_command_feedback false");
        command(server, "time set noon");
        command(server, "weather clear");
        command(server, "gamerule spawn_mobs false");
        command(server, "gamerule keep_inventory true");
        command(server, "gamerule advance_time false");
        command(server, "kill @e[type=!player]");

        // the four tiers, lined up in front of the spawn
        String[] slots = {"HEAD", "CHEST", "LEGS", "FEET"};
        for (ArmorTier tier : ArmorTier.values()) {
            double x = 0.5 + (1.5 - tier.ordinal()) * 3;
            level.setBlock(BlockPos.containing(x, ground, 10), Blocks.POLISHED_DEEPSLATE.defaultBlockState(), 3);
            ArmorStand stand = net.minecraft.world.entity.EntityType.ARMOR_STAND.create(level, EntitySpawnReason.TRIGGERED);
            stand.setPos(x, ground + 1, 10.5);
            stand.setYRot(180);
            stand.setYBodyRot(180);
            stand.setShowArms(true);
            for (ArmorPiece piece : ArmorPiece.values()) {
                stand.setItemSlot(ArcArmorItem.slot(piece), piece(tier, piece));
            }
            level.addFreshEntity(stand);
            String name = tier.name().charAt(0) + tier.name().substring(1).toLowerCase(Locale.ROOT);
            label(level, name, x, 3.2, 10.5);
            Container box = chest(level, BlockPos.containing(x, ground, 8));
            for (ArmorPiece piece : ArmorPiece.values()) {
                box.setItem(piece.ordinal(), piece(tier, piece));
            }
        }

        // shield: a button fires arrows at whoever stands on the blue pad
        pad(level, -12, 6, -10, 9, Blocks.LAPIS_BLOCK);
        for (int x = -12; x <= -10; x++) {
            BlockPos pos = new BlockPos(x, ground + 1, 15);
            level.setBlock(pos.below(), Blocks.POLISHED_DEEPSLATE.defaultBlockState(), 3);
            level.setBlock(pos, Blocks.DISPENSER.defaultBlockState().setValue(DispenserBlock.FACING, Direction.NORTH), 3);
        }
        level.setBlock(new BlockPos(-11, ground + 1, 14), Blocks.STONE_BUTTON.defaultBlockState()
                .setValue(ButtonBlock.FACE, AttachFace.WALL).setValue(ButtonBlock.FACING, Direction.NORTH), 3);
        label(level, "Shield: press the button, stand on blue", -10.5, 3, 12);
        pad(level, -15, 10, -14, 13, Blocks.MAGMA_BLOCK);
        label(level, "Shield: fire", -13.5, 2, 11.5);

        // pushback: husks appear while the player is on the pad
        pad(level, PUSHBACK.getX() - 7, PUSHBACK.getZ() - 7, PUSHBACK.getX() + 7, PUSHBACK.getZ() + 7, Blocks.PRISMARINE_BRICKS);
        label(level, "Pushback and Thorns", PUSHBACK.getX() + 0.5, 4, PUSHBACK.getZ() + 0.5);

        // Last Stand: the red square deals a killing blow
        pad(level, LAST_STAND.getX() - 4, LAST_STAND.getZ() - 4, LAST_STAND.getX() + 4, LAST_STAND.getZ() + 4, Blocks.POLISHED_BLACKSTONE);
        pad(level, LAST_STAND.getX() - 1, LAST_STAND.getZ() - 1, LAST_STAND.getX() + 1, LAST_STAND.getZ() + 1, Blocks.REDSTONE_BLOCK);
        label(level, "Last Stand: step on the red square", LAST_STAND.getX() + 0.5, 4, LAST_STAND.getZ() + 0.5);

        // flight: rings to fly through
        for (int ring = 0; ring < 4; ring++) {
            int z = 34 + ring * 12, cy = ground + 8 + ring * 6;
            for (int x = -4; x <= 4; x++) {
                for (int y = -4; y <= 4; y++) {
                    int d = x * x + y * y;
                    if (d >= 12 && d <= 20) {
                        level.setBlock(new BlockPos(x, cy + y, z), Blocks.SEA_LANTERN.defaultBlockState(), 2);
                    }
                }
            }
        }
        label(level, "Flight: double-tap jump", 0.5, 4, 28.5);

        // boots and leggings: soul sand, water, steps
        pad(level, 9, 4, 11, 24, Blocks.SOUL_SAND);
        label(level, "Soul Speed", 10.5, 2.5, 4.5);
        for (BlockPos at : BlockPos.betweenClosed(new BlockPos(13, ground - 3, 4), new BlockPos(17, ground - 1, 14))) {
            level.setBlock(at, Blocks.WATER.defaultBlockState(), 2);
        }
        label(level, "Frost Walker, Depth Strider, Respiration", 15.5, 2.5, 4.5);
        for (int step = 0; step < 8; step++) {
            for (int x = -9; x <= -7; x++) {
                for (int y = 0; y <= step; y++) {
                    level.setBlock(new BlockPos(x, ground + y, -2 - step), Blocks.STONE_BRICKS.defaultBlockState(), 2);
                }
            }
        }
        label(level, "Step Assist and Jump", -7.5, 2.5, -0.5);
        label(level, "Magnet: items drop here", 8.5, 2.5, -5.5);

        // Arc Driller's table and station
        level.setBlock(new BlockPos(3, ground, -3), BuiltInRegistries.BLOCK
                .getValue(Identifier.fromNamespaceAndPath("arcdriller", "assembly_table")).defaultBlockState(), 3);
        level.setBlock(new BlockPos(5, ground, -3), BuiltInRegistries.BLOCK
                .getValue(Identifier.fromNamespaceAndPath("arcdriller", "charging_station")).defaultBlockState(), 3);
        Container supplies = chest(level, new BlockPos(1, ground, -3));
        int slot = 0;
        for (var item : ModContent.items().values()) {
            if (!(item instanceof ArcArmorItem) && slot < supplies.getContainerSize()) {
                ItemStack stack = new ItemStack(item);
                stack.setCount(stack.getMaxStackSize());
                supplies.setItem(slot++, stack);
            }
        }
        label(level, "Assembly Table and chips", 3.5, 2.5, -2.5);

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            player.teleportTo(0.5, ground, 0.5);
            player.getInventory().clearContent();
            for (ArmorPiece piece : ArmorPiece.values()) {
                player.setItemSlot(ArcArmorItem.slot(piece), piece(ArmorTier.SINGULARITY, piece));
            }
            player.getInventory().setItem(0, new ItemStack(Items.DIAMOND_SWORD));
            player.getInventory().setItem(8, new ItemStack(Items.COOKED_BEEF, 64));
        }
        built = true;
        System.out.println("ARCARMOR-SHOWCASE ready");
    }

    /** Keeps the armor charged and the stations working. */
    private static void keep(MinecraftServer server) {
        if (!built) {
            return;
        }
        ticks++;
        ServerLevel level = server.overworld();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            BlockPos below = player.blockPosition().below();
            boolean square = level.getBlockState(below).is(Blocks.REDSTONE_BLOCK);
            if (!square && player.onGround()) {
                ON_SQUARE.remove(player.getUUID());
            }
            if (square && player.isAlive() && !player.isCreative() && ON_SQUARE.add(player.getUUID())) {
                player.hurtServer(level, level.damageSources().magic(), 10_000.0F);
            }
            if (ticks % 100 == 0) {
                for (ArmorPiece piece : ArmorPiece.values()) {
                    ItemStack stack = Worn.stack(player, piece);
                    if (stack.getItem() instanceof ArcTool tool) {
                        ArcDrillItem.setEnergy(stack, tool.toolCapacity(stack));
                    }
                }
                player.getFoodData().setFoodLevel(20);
            }
            AABB pen = new AABB(PUSHBACK.atY(ground)).inflate(8, 5, 8);
            var husks = level.getEntitiesOfClass(Husk.class, pen.inflate(10));
            if (pen.contains(player.position())) {
                if (husks.size() < 5 && ticks % 40 == 0) {
                    Mob husk = net.minecraft.world.entity.EntityType.HUSK.create(level, EntitySpawnReason.TRIGGERED);
                    double angle = level.getRandom().nextDouble() * Math.PI * 2;
                    husk.setPos(PUSHBACK.getX() + Math.cos(angle) * 7, ground, PUSHBACK.getZ() + Math.sin(angle) * 7);
                    husk.setPersistenceRequired();
                    level.addFreshEntity(husk);
                }
            } else {
                husks.forEach(Husk::discard);
            }
        }
        if (ticks % 20 == 0) {
            // a flat world's slimes, which split when killed
            level.getEntitiesOfClass(net.minecraft.world.entity.monster.Slime.class,
                    new AABB(0, ground - 5, 0, 1, ground + 60, 1).inflate(120, 0, 120)).forEach(net.minecraft.world.entity.Entity::discard);
        }
        if (ticks % 100 == 0) {
            for (int x = -12; x <= -10; x++) {
                if (level.getBlockEntity(new BlockPos(x, ground + 1, 15)) instanceof Container dispenser) {
                    dispenser.setItem(0, new ItemStack(Items.ARROW, 64));
                }
            }
            AABB drop = new AABB(new BlockPos(8, ground, -6)).inflate(2);
            if (level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, drop).size() < 4) {
                level.addFreshEntity(new net.minecraft.world.entity.item.ItemEntity(level, 8.5, ground + 1, -5.5, new ItemStack(Items.DIAMOND)));
            }
        }
    }

    private static final double[][] SHOTS = {
            {0.5, 2.5, -1, 0, 12}, {-11, 2.5, 3, 0, 12}, {-22, 6, 8, 0, 25}, {22, 6, 10, 0, 28}, {0.5, 10, 16, 0, -8}, {13, 6, -3, 0, 25}};

    private static void shots(Minecraft minecraft) {
        int step = 100, index = shotTicks / step, phase = shotTicks % step;
        shotTicks++;
        if (index >= SHOTS.length) {
            System.out.println("ARCARMOR-SHOTS done");
            minecraft.stop();
            return;
        }
        double[] s = SHOTS[index];
        MinecraftServer server = minecraft.getSingleplayerServer();
        if (phase == 0) {
            server.execute(() -> {
                command(server, "gamemode spectator @p");
                command(server, "tp @p " + s[0] + " " + (ground + s[1]) + " " + s[2] + " " + s[3] + " " + s[4]);
            });
        } else if (phase == step - 2) {
            Screenshot.grab(minecraft.gameDirectory, "arcarmor_showcase_" + index + ".png", minecraft.getMainRenderTarget(),
                    1, message -> { });
        }
    }
}
