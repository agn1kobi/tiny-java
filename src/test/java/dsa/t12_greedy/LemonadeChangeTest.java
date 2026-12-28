package dsa.t12_greedy;

import static dsa.t12_greedy.LemonadeChange.canGiveChange;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LemonadeChangeTest {

    @Test
    void works() {
        assertTrue(canGiveChange(new int[] {5, 5, 5, 10, 20}));
    }

    @Test
    void runsOutOfFives() {
        assertFalse(canGiveChange(new int[] {5, 5, 10, 10, 20}));
    }

    @Test
    void firstCustomerPaysWithTen() {
        assertFalse(canGiveChange(new int[] {10, 5}));
    }

    @Test
    void changeInFivesOnly() {
        assertTrue(canGiveChange(new int[] {5, 5, 5, 20}));
    }

    @Test
    void keepsFivesForLater() {
        assertTrue(canGiveChange(new int[] {5, 5, 5, 5, 10, 20, 10}));
    }

    @Test
    void noCustomers() {
        assertTrue(canGiveChange(new int[] {}));
    }
}
