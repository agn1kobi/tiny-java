package dsa.t10_heaps;

import static dsa.t10_heaps.LastStoneWeight.lastStoneWeight;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LastStoneWeightTest {

    @Test
    void manyStones() {
        assertEquals(1, lastStoneWeight(new int[] {2, 7, 4, 1, 8, 1}));
    }

    @Test
    void singleStone() {
        assertEquals(3, lastStoneWeight(new int[] {3}));
    }

    @Test
    void twoEqualStones() {
        assertEquals(0, lastStoneWeight(new int[] {5, 5}));
    }

    @Test
    void twoDifferentStones() {
        assertEquals(4, lastStoneWeight(new int[] {2, 6}));
    }

    @Test
    void leftoverStoneIsUsedAgain() {
        assertEquals(0, lastStoneWeight(new int[] {10, 4, 6}));
    }
}
