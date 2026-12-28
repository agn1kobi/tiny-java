package dsa.t15_dp_1d;

import static dsa.t15_dp_1d.HouseRobber.maxLoot;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HouseRobberTest {

    @Test
    void fourHouses() {
        assertEquals(4, maxLoot(new int[] {1, 2, 3, 1}));
    }

    @Test
    void fiveHouses() {
        assertEquals(12, maxLoot(new int[] {2, 7, 9, 3, 1}));
    }

    @Test
    void skipTwoInARow() {
        assertEquals(18, maxLoot(new int[] {9, 1, 1, 9}));
    }

    @Test
    void oneHouse() {
        assertEquals(5, maxLoot(new int[] {5}));
    }

    @Test
    void twoHouses() {
        assertEquals(8, maxLoot(new int[] {3, 8}));
    }

    @Test
    void noHouses() {
        assertEquals(0, maxLoot(new int[] {}));
    }
}
