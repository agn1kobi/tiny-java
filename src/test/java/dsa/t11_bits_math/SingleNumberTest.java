package dsa.t11_bits_math;

import static dsa.t11_bits_math.SingleNumber.singleNumber;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SingleNumberTest {

    @Test
    void atTheStart() {
        assertEquals(4, singleNumber(new int[] {4, 1, 2, 1, 2}));
    }

    @Test
    void atTheEnd() {
        assertEquals(1, singleNumber(new int[] {2, 2, 1}));
    }

    @Test
    void onlyOneNumber() {
        assertEquals(7, singleNumber(new int[] {7}));
    }

    @Test
    void negativeNumber() {
        assertEquals(-3, singleNumber(new int[] {5, -3, 5}));
    }

    @Test
    void zero() {
        assertEquals(0, singleNumber(new int[] {6, 0, 6}));
    }
}
