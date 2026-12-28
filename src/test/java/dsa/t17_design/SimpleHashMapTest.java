package dsa.t17_design;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SimpleHashMapTest {

    @Test
    void storesValues() {
        SimpleHashMap map = new SimpleHashMap();
        map.put(1, 10);
        map.put(2, 20);
        assertEquals(10, map.get(1));
        assertEquals(20, map.get(2));
    }

    @Test
    void missingKey() {
        assertEquals(-1, new SimpleHashMap().get(5));
    }

    @Test
    void replacesTheOldValue() {
        SimpleHashMap map = new SimpleHashMap();
        map.put(1, 10);
        map.put(1, 20);
        assertEquals(20, map.get(1));
    }

    @Test
    void removes() {
        SimpleHashMap map = new SimpleHashMap();
        map.put(1, 10);
        map.put(2, 20);
        map.remove(1);
        map.remove(99);
        assertEquals(-1, map.get(1));
        assertEquals(20, map.get(2));
    }

    @Test
    void manyKeys() {
        SimpleHashMap map = new SimpleHashMap();
        for (int key = 0; key < 5_000; key++) {
            map.put(key * 1_000, key);
        }
        for (int key = 0; key < 5_000; key++) {
            assertEquals(key, map.get(key * 1_000));
        }
    }
}
