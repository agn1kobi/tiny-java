package dsa.t06_binary_search;

import static dsa.t06_binary_search.SearchRotatedArray.searchRotated;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class SearchRotatedArrayTest {

    @Test
    void inTheSmallPart() {
        assertEquals(4, searchRotated(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
    }

    @Test
    void inTheLargePart() {
        assertEquals(1, searchRotated(new int[] {4, 5, 6, 7, 0, 1, 2}, 5));
    }

    @Test
    void missing() {
        assertEquals(-1, searchRotated(new int[] {4, 5, 6, 7, 0, 1, 2}, 3));
    }

    @Test
    void notRotated() {
        assertEquals(2, searchRotated(new int[] {1, 2, 3, 4}, 3));
    }

    @Test
    void twoNumbers() {
        assertEquals(1, searchRotated(new int[] {3, 1}, 1));
    }

    @Test
    void lastNumber() {
        assertEquals(4, searchRotated(new int[] {5, 1, 2, 3, 4}, 4));
    }

    @Test
    void singleNumberMissing() {
        assertEquals(-1, searchRotated(new int[] {1}, 0));
    }

    @Test
    void targetInTheUnsortedRightHalf() {
        assertEquals(5, searchRotated(new int[] {4, 5, 6, 7, 0, 1, 2}, 1));
    }

    @Test
    void targetInTheSortedRightHalf() {
        assertEquals(5, searchRotated(new int[] {6, 7, 0, 1, 2, 4, 5}, 4));
    }

    @Test
    void targetInTheUnsortedLeftHalf() {
        assertEquals(1, searchRotated(new int[] {6, 7, 0, 1, 2, 4, 5}, 7));
    }

    @Test
    void firstNumber() {
        assertEquals(0, searchRotated(new int[] {4, 5, 6, 7, 0, 1, 2}, 4));
    }

    @Test
    void lastNumberInTheUnsortedHalf() {
        assertEquals(6, searchRotated(new int[] {4, 5, 6, 7, 0, 1, 2}, 2));
    }

    @Test
    void twoNumbersRotated() {
        assertEquals(0, searchRotated(new int[] {3, 1}, 3));
        assertEquals(1, searchRotated(new int[] {3, 1}, 1));
    }

    // Rotates [1, 3, 5, 7, ...] every possible way. Odd targets are there, even ones are not.
    @Test
    void everyRotationOfEverySize() {
        for (int size = 0; size <= 12; size++) {
            for (int start = 0; start < Math.max(size, 1); start++) {
                int[] numbers = new int[size];
                for (int i = 0; i < size; i++) {
                    numbers[i] = 2 * ((start + i) % size) + 1;
                }
                for (int i = 0; i < size; i++) {
                    check(i, numbers, numbers[i]);
                }
                for (int missing = 0; missing <= 2 * size; missing += 2) {
                    check(-1, numbers, missing);
                }
            }
        }
    }

    private static void check(int expected, int[] numbers, int target) {
        assertEquals(expected, searchRotated(numbers, target),
                "numbers " + Arrays.toString(numbers) + ", target " + target);
    }
}
