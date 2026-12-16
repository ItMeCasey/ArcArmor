package com.itmecasey.arcarmor.script;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.logging.Logger;

/**
 * Events scripts listen to: {@code absorbed} (the shield took damage), {@code pushback} (hostile mobs or projectiles were thrown
 * back) and {@code last_stand} (a killing blow was stopped). A listener that throws is logged as one line and skipped.
 */
public final class ScriptEvents {
    public static final Set<String> NAMES = Set.of("absorbed", "pushback", "last_stand");

    private static final Logger LOG = Logger.getLogger("arcarmor");

    private record Listener(String owner, String name, Consumer<Event> call) {
    }

    private static final List<Listener> LISTENERS = new CopyOnWriteArrayList<>();

    /**
     * What a listener receives. {@code subject} is the damage type (absorbed, last_stand) or empty (pushback); {@code amount} is
     * the health points absorbed, the things thrown back, or the health the player was left with.
     */
    public record Event(String name, String player, String dimension, int x, int y, int z, String subject, double amount) {
    }

    private ScriptEvents() {
    }

    static void on(String owner, String name, Consumer<Event> listener) {
        if (!NAMES.contains(name)) {
            throw new IllegalArgumentException("ArcArmor: unknown event " + name + ", use one of absorbed, pushback, last_stand");
        }
        LISTENERS.add(new Listener(owner, name, listener));
    }

    /** Drops the listeners one kind of script registered, so that a reload does not stack them. */
    public static void clear(String owner) {
        LISTENERS.removeIf(listener -> listener.owner().equals(owner));
    }

    /** Cheap when nobody listens, so that the game code can skip collecting the values. */
    public static boolean heard(String name) {
        return LISTENERS.stream().anyMatch(listener -> listener.name().equals(name));
    }

    public static void fire(Event event) {
        for (Listener listener : LISTENERS) {
            if (listener.name().equals(event.name())) {
                try {
                    listener.call().accept(event);
                } catch (RuntimeException | LinkageError e) {
                    LOG.warning("Arc Armor: a script listener for " + event.name() + " failed: " + e);
                }
            }
        }
    }
}
