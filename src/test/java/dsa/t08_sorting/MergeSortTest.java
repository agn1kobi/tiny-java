package dsa.t08_sorting;

import static dsa.t08_sorting.MergeSort.sort;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MergeSortTest {

    @Test
    void evenLength() {
        assertArrayEquals(new int[] {1, 2, 3, 5}, sort(new int[] {5, 2, 3, 1}));
    }

    @Test
    void oddLength() {
        assertArrayEquals(new int[] {1, 2, 3}, sort(new int[] {3, 1, 2}));
    }

    @Test
    void repeatsAndNegatives() {
        assertArrayEquals(new int[] {-3, -1, 0, 4, 4}, sort(new int[] {4, -1, 4, 0, -3}));
    }

    @Test
    void alreadySorted() {
        assertArrayEquals(new int[] {1, 2, 3, 4}, sort(new int[] {1, 2, 3, 4}));
    }

    @Test
    void reversed() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, sort(new int[] {5, 4, 3, 2, 1}));
    }

    @Test
    void singleNumber() {
        assertArrayEquals(new int[] {1}, sort(new int[] {1}));
    }

    @Test
    void emptyArray() {
        assertArrayEquals(new int[] {}, sort(new int[] {}));
    }

    @Test
    void largeArray() {
        int[] numbers = new Random(1).ints(100_000).toArray();
        int[] expected = numbers.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, sort(numbers));
    }
}
