package com.blocksremaining;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class BlockCounterTest {
    private final Object wool = new Object();
    private final Object stone = new Object();
    private final Object sword = new Object();
    private final BlockCounter.Stack[] inventory = new BlockCounter.Stack[36];

    private BlockCounter.Stack block(Object item, int metadata, int count) {
        return new BlockCounter.Stack(true, item, metadata, count);
    }

    @Test void inventoryHotbarAndSelectedStack() {
        inventory[0] = block(wool, 0, 32);
        inventory[8] = block(stone, 0, 12);
        inventory[9] = block(wool, 1, 64);
        inventory[35] = new BlockCounter.Stack(false, sword, 0, 1);
        assertEquals(108, BlockCounter.count(0, false, inventory[0], i -> inventory[i]));
        assertEquals(44, BlockCounter.count(1, false, inventory[0], i -> inventory[i]));
        assertEquals(32, BlockCounter.count(2, false, inventory[0], i -> inventory[i]));
        assertEquals(0, BlockCounter.count(2, false, inventory[35], i -> inventory[i]));
    }

    @Test void selectedTypeRequiresMatchingItemAndMetadata() {
        inventory[0] = block(wool, 0, 32);
        inventory[9] = block(wool, 0, 16);
        inventory[10] = block(wool, 1, 64);
        inventory[11] = block(stone, 0, 64);
        assertEquals(48, BlockCounter.count(0, true, inventory[0], i -> inventory[i]));
        assertEquals(0, BlockCounter.count(0, true, null, i -> inventory[i]));
        assertEquals(0, BlockCounter.count(0, true, new BlockCounter.Stack(false, sword, 0, 1), i -> inventory[i]));
    }

    @Test void emptyAndNonPositiveStacksDoNotCount() {
        inventory[0] = block(wool, 0, -1);
        inventory[1] = block(wool, 0, 0);
        assertEquals(0, BlockCounter.count(0, false, null, i -> inventory[i]));
    }
}
