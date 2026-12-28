package dsa.t06_binary_search;

import static dsa.t06_binary_search.SearchInsertPosition.searchInsert;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
