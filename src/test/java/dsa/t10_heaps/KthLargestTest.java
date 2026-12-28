package dsa.t10_heaps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KthLargestTest {

    @Test
    void thirdLargest() {
        KthLargest scores = new KthLargest(3, new int[] {4, 5, 8, 2});
        assertEquals(4, scores.add(3));
        assertEquals(5, scores.add(5));
        assertEquals(5, scores.add(10));
        assertEquals(8, scores.add(9));
        assertEquals(8, scores.add(4));
    }

    @Test
    void largest() {
        KthLargest scores = new KthLargest(1, new int[] {});
        assertEquals(-3, scores.add(-3));
        assertEquals(-2, scores.add(-2));
        assertEquals(-2, scores.add(-4));
    }

    @Test
    void repeatsCountSeparately() {
        KthLargest scores = new KthLargest(2, new int[] {7});
        assertEquals(7, scores.add(7));
        assertEquals(7, scores.add(9));
    }
}
