package dsa.t11_bits_math;

import static dsa.t11_bits_math.Power.power;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class PowerTest {

    @Test
    void evenExponent() {
        assertEquals(1024.0, power(2.0, 10), 1e-9);
    }

    @Test
    void oddExponent() {
        assertEquals(27.0, power(3.0, 3), 1e-9);
    }

    @Test
    void negativeExponent() {
        assertEquals(0.25, power(2.0, -2), 1e-9);
    }

    @Test
    void zeroExponent() {
        assertEquals(1.0, power(5.0, 0), 1e-9);
    }

    @Test
    void negativeBase() {
        assertEquals(-8.0, power(-2.0, 3), 1e-9);
    }

    @Test
    void hugeExponent() {
        double result = assertTimeoutPreemptively(Duration.ofMillis(500), () -> power(1.000000001, 2_000_000_000));
        assertEquals(7.389, result, 0.001);
    }

    @Test
    void smallestIntExponent() {
        double result = assertTimeoutPreemptively(Duration.ofMillis(500), () -> power(-1.0, Integer.MIN_VALUE));
        assertEquals(1.0, result, 1e-9);
    }
}
