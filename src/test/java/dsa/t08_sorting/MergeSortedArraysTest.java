package dsa.t08_sorting;

import static dsa.t08_sorting.MergeSortedArrays.mergeSorted;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class MergeSortedArraysTest {

    @Test
    void mixed() {
        assertArrayEquals(new int[] {1, 2, 3, 3, 5}, mergeSorted(new int[] {1, 3, 5}, new int[] {2, 3}));
    }

    @Test
    void secondIsAllSmaller() {
        assertArrayEquals(new int[] {1, 2, 8, 9}, mergeSorted(new int[] {8, 9}, new int[] {1, 2}));
    }

    @Test
    void differentLengths() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, mergeSorted(new int[] {3}, new int[] {1, 2, 4, 5}));
    }

    @Test
    void firstIsEmpty() {
        assertArrayEquals(new int[] {1, 2}, mergeSorted(new int[] {}, new int[] {1, 2}));
    }

    @Test
    void secondIsEmpty() {
        assertArrayEquals(new int[] {1, 2}, mergeSorted(new int[] {1, 2}, new int[] {}));
    }

    @Test
    void bothEmpty() {
        assertArrayEquals(new int[] {}, mergeSorted(new int[] {}, new int[] {}));
    }
}
