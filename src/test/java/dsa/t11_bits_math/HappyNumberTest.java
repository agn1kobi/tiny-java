package dsa.t11_bits_math;

import static dsa.t11_bits_math.HappyNumber.isHappy;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HappyNumberTest {

    @Test
    void happy() {
        assertTrue(isHappy(19));
    }

    @Test
    void goesRoundInALoop() {
        assertFalse(isHappy(2));
    }

    @Test
    void one() {
        assertTrue(isHappy(1));
    }

    @Test
    void seven() {
        assertTrue(isHappy(7));
    }

    @Test
    void four() {
        assertFalse(isHappy(4));
    }

    @Test
    void largeNumber() {
        assertTrue(isHappy(1000000));
    }
}
