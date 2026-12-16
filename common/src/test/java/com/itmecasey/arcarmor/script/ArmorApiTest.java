package com.itmecasey.arcarmor.script;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class ArmorApiTest {
    private final ArmorApi api = new ArmorApi("TEST");

    @AfterEach
    void clear() {
        api.clearListeners();
    }

    @Test
    void listenersHearTheirEventUntilCleared() {
        List<Double> heard = new ArrayList<>();
        api.on("absorbed", event -> heard.add(event.amount()));
        ScriptEvents.fire(new ScriptEvents.Event("absorbed", "p", "d", 0, 0, 0, "generic", 4.5));
        ScriptEvents.fire(new ScriptEvents.Event("pushback", "p", "d", 0, 0, 0, "", 2));
        assertEquals(List.of(4.5), heard);
        api.clearListeners();
        assertFalse(ScriptEvents.heard("absorbed"));
    }

    @Test
    void aListenerThatThrowsIsSkipped() {
        api.on("pushback", event -> {
            throw new IllegalStateException("script bug");
        });
        ScriptEvents.fire(new ScriptEvents.Event("pushback", "p", "d", 0, 0, 0, "", 1));
    }

    @Test
    void unknownEventsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> api.on("nope", event -> { }));
    }

    @Test
    void readsComeFromTheRules() {
        assertEquals(90, api.tierStats("singularity").get("absorption"));
        assertEquals(500_000, api.capacity("spark", 5));
        assertEquals(true, api.slots("singularity", "chestplate").contains("flight"));
        assertNull(api.worn("nobody"));
    }
}
