package dsa.t03_two_pointers;

import static dsa.t03_two_pointers.SquaresOfSortedArray.sortedSquares;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SquaresOfSortedArrayTest {

    @Test
    void mixedSigns() {
        assertArrayEquals(new int[] {0, 1, 9, 16, 100}, sortedSquares(new int[] {-4, -1, 0, 3, 10}));
    }

    @Test
    void allPositive() {
        assertArrayEquals(new int[] {1, 4, 9}, sortedSquares(new int[] {1, 2, 3}));
    }

    @Test
    void allNegative() {
        assertArrayEquals(new int[] {1, 4, 9}, sortedSquares(new int[] {-3, -2, -1}));
    }

    @Test
    void sameSizeBothSigns() {
        assertArrayEquals(new int[] {4, 4}, sortedSquares(new int[] {-2, 2}));
    }

    @Test
    void singleNumber() {
        assertArrayEquals(new int[] {25}, sortedSquares(new int[] {-5}));
    }

    @Test
    void emptyArray() {
        assertArrayEquals(new int[] {}, sortedSquares(new int[] {}));
    }
}
