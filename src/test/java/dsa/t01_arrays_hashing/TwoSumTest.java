package dsa.t01_arrays_hashing;

import static dsa.t01_arrays_hashing.TwoSum.twoSum;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class TwoSumTest {

    @Test
    void answerAtTheStart() {
        assertArrayEquals(new int[] {0, 1}, twoSum(new int[] {2, 7, 11, 15}, 9));
    }

    @Test
    void answerInTheMiddle() {
        assertArrayEquals(new int[] {1, 2}, twoSum(new int[] {3, 2, 4}, 6));
    }

    @Test
    void sameNumberTwice() {
        assertArrayEquals(new int[] {0, 1}, twoSum(new int[] {3, 3}, 6));
    }

    @Test
    void doesNotUseOneIndexTwice() {
        assertArrayEquals(new int[] {0, 2}, twoSum(new int[] {4, 1, 5, 7}, 9));
    }

    @Test
    void negativeNumbers() {
        assertArrayEquals(new int[] {1, 3}, twoSum(new int[] {5, -2, 9, -6}, -8));
    }

    @Test
    void zeros() {
        assertArrayEquals(new int[] {0, 3}, twoSum(new int[] {0, 4, 3, 0}, 0));
    }
}
