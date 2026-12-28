package dsa.t06_binary_search;

import static dsa.t06_binary_search.BinarySearch.search;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BinarySearchTest {

    @Test
    void inTheRightHalf() {
        assertEquals(4, search(new int[] {-1, 0, 3, 5, 9, 12}, 9));
    }

    @Test
    void missing() {
        assertEquals(-1, search(new int[] {-1, 0, 3, 5, 9, 12}, 2));
    }

    @Test
    void firstNumber() {
        assertEquals(0, search(new int[] {1, 2, 3, 4}, 1));
    }

    @Test
    void lastNumber() {
        assertEquals(3, search(new int[] {1, 2, 3, 4}, 4));
    }

    @Test
    void singleNumberFound() {
        assertEquals(0, search(new int[] {5}, 5));
    }

    @Test
    void singleNumberMissing() {
        assertEquals(-1, search(new int[] {5}, 6));
    }

    @Test
    void emptyArray() {
        assertEquals(-1, search(new int[] {}, 1));
    }
}
