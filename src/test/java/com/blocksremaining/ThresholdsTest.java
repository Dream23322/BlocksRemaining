package com.blocksremaining;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ThresholdsTest {
    @Test void coloursAreStrictlyBelowAndDisabledByDefault() {
        assertEquals(Thresholds.Color.NORMAL, Thresholds.color(0, false, 64, false, 16));
        assertEquals(Thresholds.Color.NORMAL, Thresholds.color(64, true, 64, true, 16));
        assertEquals(Thresholds.Color.YELLOW, Thresholds.color(63, true, 64, true, 16));
        assertEquals(Thresholds.Color.YELLOW, Thresholds.color(16, true, 64, true, 16));
        assertEquals(Thresholds.Color.RED, Thresholds.color(15, true, 64, true, 16));
    }

    @Test void redWinsEvenWhenThresholdsOverlapOrAreReversed() {
        assertEquals(Thresholds.Color.RED, Thresholds.color(5, true, 10, true, 20));
        assertEquals(Thresholds.Color.RED, Thresholds.color(15, true, 10, true, 20));
        assertEquals(Thresholds.Color.YELLOW, Thresholds.color(5, true, 10, false, 20));
    }

    @Test void visibilityHonoursBothIndependentOptions() {
        assertTrue(Thresholds.visible(64, false, false, 64));
        assertFalse(Thresholds.visible(64, false, true, 64));
        assertTrue(Thresholds.visible(63, false, true, 64));
        assertTrue(Thresholds.visible(0, false, true, 64));
        assertFalse(Thresholds.visible(0, true, true, 64));
        assertFalse(Thresholds.visible(0, false, true, 0));
    }
}
