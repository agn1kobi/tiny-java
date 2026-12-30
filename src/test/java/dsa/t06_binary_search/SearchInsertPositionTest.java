package dsa.t06_binary_search;

import static dsa.t06_binary_search.SearchInsertPosition.searchInsert;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class SearchInsertPositionTest {

    @Test
    void found() {
        assertEquals(2, searchInsert(new int[] {1, 3, 5, 6}, 5));
    }

    @Test
    void goesInTheMiddle() {
        assertEquals(1, searchInsert(new int[] {1, 3, 5, 6}, 2));
    }

    @Test
    void goesAtTheEnd() {
        assertEquals(4, searchInsert(new int[] {1, 3, 5, 6}, 7));
    }

    @Test
    void goesAtTheStart() {
        assertEquals(0, searchInsert(new int[] {1, 3, 5, 6}, 0));
    }

    @Test
    void singleSmallerNumber() {
        assertEquals(1, searchInsert(new int[] {1}, 2));
    }

    @Test
    void emptyArray() {
        assertEquals(0, searchInsert(new int[] {}, 3));
    }

    @Test
    void goesBetweenTheLastTwo() {
        assertEquals(2, searchInsert(new int[] {1, 3, 5}, 4));
    }

    @Test
    void twoNumbersGoesAtTheStart() {
        assertEquals(0, searchInsert(new int[] {1, 3}, 0));
    }

    @Test
    void twoNumbersGoesInTheMiddle() {
        assertEquals(1, searchInsert(new int[] {1, 3}, 2));
    }

    // Arrays look like [1, 3, 5, 7, ...], so the right answer is always target / 2.
    @Test
    void everyPositionInEverySize() {
        for (int size = 0; size <= 20; size++) {
            int[] numbers = new int[size];
            for (int i = 0; i < size; i++) {
                numbers[i] = 2 * i + 1;
            }
            for (int target = 0; target <= 2 * size; target++) {
                assertEquals(target / 2, searchInsert(numbers, target),
                        "numbers " + Arrays.toString(numbers) + ", target " + target);
            }
        }
    }
}
