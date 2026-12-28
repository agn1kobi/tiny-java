package dsa.t07_sliding_window;

import static dsa.t07_sliding_window.MaxSumOfK.maxSumOfK;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MaxSumOfKTest {

    @Test
    void inTheMiddle() {
        assertEquals(9, maxSumOfK(new int[] {2, 1, 5, 1, 3, 2}, 3));
    }

    @Test
    void atTheStart() {
        assertEquals(17, maxSumOfK(new int[] {9, 8, 1, 1}, 2));
    }

    @Test
    void atTheEnd() {
        assertEquals(17, maxSumOfK(new int[] {1, 1, 8, 9}, 2));
    }

    @Test
    void negativeNumbers() {
        assertEquals(-2, maxSumOfK(new int[] {-5, -2, -3}, 1));
    }

    @Test
    void negativeSum() {
        assertEquals(-5, maxSumOfK(new int[] {-5, -2, -3}, 2));
    }

    @Test
    void wholeArray() {
        assertEquals(6, maxSumOfK(new int[] {1, 2, 3}, 3));
    }
}
