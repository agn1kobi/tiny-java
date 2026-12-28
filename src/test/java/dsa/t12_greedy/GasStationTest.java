package dsa.t12_greedy;

import static dsa.t12_greedy.GasStation.startStation;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GasStationTest {

    @Test
    void startLaterInTheCircle() {
        assertEquals(3, startStation(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2}));
    }

    @Test
    void impossible() {
        assertEquals(-1, startStation(new int[] {2, 3, 4}, new int[] {3, 4, 3}));
    }

    @Test
    void startAtTheFirst() {
        assertEquals(0, startStation(new int[] {5, 1, 1}, new int[] {1, 2, 3}));
    }

    @Test
    void startAtTheLast() {
        assertEquals(2, startStation(new int[] {1, 1, 5}, new int[] {2, 3, 1}));
    }

    @Test
    void singleStationWorks() {
        assertEquals(0, startStation(new int[] {4}, new int[] {4}));
    }

    @Test
    void singleStationFails() {
        assertEquals(-1, startStation(new int[] {3}, new int[] {4}));
    }
}
