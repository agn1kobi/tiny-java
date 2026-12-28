package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P03IndexOfLargest.indexOfLargest;

import org.junit.jupiter.api.Test;

class P03IndexOfLargestTest {

    @Test
    void largestInTheMiddle() {
        assertEquals(1, indexOfLargest(new int[] {3, 9, 4}));
    }

    @Test
    void largestAtTheEnd() {
        assertEquals(2, indexOfLargest(new int[] {1, 2, 8}));
    }

    @Test
    void singleNumber() {
        assertEquals(0, indexOfLargest(new int[] {42}));
    }

    @Test
    void returnsTheFirstWhenTied() {
        assertEquals(0, indexOfLargest(new int[] {5, 5, 2}));
    }

    @Test
    void worksWhenEverythingIsNegative() {
        assertEquals(1, indexOfLargest(new int[] {-7, -2, -9}));
    }
}
