package dsa.t07_sliding_window;

import static dsa.t07_sliding_window.NearbyDuplicate.hasNearbyDuplicate;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NearbyDuplicateTest {

    @Test
    void exactlyKApart() {
        assertTrue(hasNearbyDuplicate(new int[] {1, 2, 3, 1}, 3));
    }

    @Test
    void tooFarApart() {
        assertFalse(hasNearbyDuplicate(new int[] {1, 2, 3, 1, 2, 3}, 2));
    }

    @Test
    void nextToEachOther() {
        assertTrue(hasNearbyDuplicate(new int[] {5, 7, 7}, 1));
    }

    @Test
    void farThenClose() {
        assertTrue(hasNearbyDuplicate(new int[] {1, 0, 0, 1, 1}, 1));
    }

    @Test
    void noRepeats() {
        assertFalse(hasNearbyDuplicate(new int[] {1, 2, 3}, 5));
    }

    @Test
    void kIsZero() {
        assertFalse(hasNearbyDuplicate(new int[] {1, 1}, 0));
    }
}
