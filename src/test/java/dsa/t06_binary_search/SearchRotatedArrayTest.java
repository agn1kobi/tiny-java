package dsa.t06_binary_search;

import static dsa.t06_binary_search.SearchRotatedArray.searchRotated;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
