package dsa.t10_heaps;

import static dsa.t10_heaps.TopKFrequent.topKFrequent;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import org.junit.jupiter.api.Test;

class TopKFrequentTest {

    @Test
    void topTwo() {
        assertEquals(Set.of(1, 2), topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2));
    }

    @Test
    void topOne() {
        assertEquals(Set.of(4), topKFrequent(new int[] {9, 4, 4, 8}, 1));
    }

    @Test
    void largeNumbersAreNotFrequentNumbers() {
        assertEquals(Set.of(1), topKFrequent(new int[] {100, 1, 1, 99}, 1));
    }

    @Test
    void negativeNumbers() {
        assertEquals(Set.of(-1, 2), topKFrequent(new int[] {-1, -1, 2, 2, 3}, 2));
    }

    @Test
    void everything() {
        assertEquals(Set.of(5, 6), topKFrequent(new int[] {5, 6}, 2));
    }
}
