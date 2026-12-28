package dsa.t03_two_pointers;

import static dsa.t03_two_pointers.ContainerWithMostWater.maxWater;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContainerWithMostWaterTest {

    @Test
    void manyWalls() {
        assertEquals(49, maxWater(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
    }

    @Test
    void twoWalls() {
        assertEquals(1, maxWater(new int[] {1, 1}));
    }

    @Test
    void wideBeatsTall() {
        assertEquals(12, maxWater(new int[] {4, 3, 2, 4}));
    }

    @Test
    void tallBeatsWide() {
        assertEquals(100, maxWater(new int[] {1, 100, 100, 1}));
    }

    @Test
    void goingUp() {
        assertEquals(6, maxWater(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    void zeroHeight() {
        assertEquals(0, maxWater(new int[] {0, 5}));
    }
}
