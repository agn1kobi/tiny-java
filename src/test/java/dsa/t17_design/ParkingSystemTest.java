package dsa.t17_design;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ParkingSystemTest {

    @Test
    void fillsUp() {
        ParkingSystem garage = new ParkingSystem(1, 1, 0);
        assertTrue(garage.park(1));
        assertTrue(garage.park(2));
        assertFalse(garage.park(3));
        assertFalse(garage.park(1));
    }

    @Test
    void sizesAreSeparate() {
        ParkingSystem garage = new ParkingSystem(0, 0, 2);
        assertFalse(garage.park(1));
        assertFalse(garage.park(2));
        assertTrue(garage.park(3));
        assertTrue(garage.park(3));
        assertFalse(garage.park(3));
    }

    @Test
    void staysFull() {
        ParkingSystem garage = new ParkingSystem(1, 0, 0);
        assertTrue(garage.park(1));
        assertFalse(garage.park(1));
        assertFalse(garage.park(1));
    }
}
