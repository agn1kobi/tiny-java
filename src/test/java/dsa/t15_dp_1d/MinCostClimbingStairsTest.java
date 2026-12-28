package dsa.t15_dp_1d;

import static dsa.t15_dp_1d.MinCostClimbingStairs.minCost;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MinCostClimbingStairsTest {

    @Test
    void startOnTheSecondStep() {
        assertEquals(15, minCost(new int[] {10, 15, 20}));
    }

    @Test
    void avoidsExpensiveSteps() {
        assertEquals(6, minCost(new int[] {1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
    }

    @Test
    void twoSteps() {
        assertEquals(3, minCost(new int[] {3, 8}));
    }

    @Test
    void freeSteps() {
        assertEquals(0, minCost(new int[] {0, 0, 0}));
    }

    @Test
    void skippingTwoIsNotAllowed() {
        assertEquals(5, minCost(new int[] {5, 5, 9, 0}));
    }
}
