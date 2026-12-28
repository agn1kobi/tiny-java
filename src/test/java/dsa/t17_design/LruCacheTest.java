package dsa.t17_design;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LruCacheTest {

    @Test
    void removesTheOldest() {
        LruCache cache = new LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void getCountsAsUsing() {
        LruCache cache = new LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1));
        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        assertEquals(10, cache.get(1));
    }

    @Test
    void replacingCountsAsUsing() {
        LruCache cache = new LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(1, 11);
        cache.put(3, 30);
        assertEquals(11, cache.get(1));
        assertEquals(-1, cache.get(2));
    }

    @Test
    void replacingDoesNotRemoveAnything() {
        LruCache cache = new LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(2, 21);
        assertEquals(10, cache.get(1));
        assertEquals(21, cache.get(2));
    }

    @Test
    void capacityOne() {
        LruCache cache = new LruCache(1);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }

    @Test
    void missingKey() {
        assertEquals(-1, new LruCache(1).get(5));
    }
}
