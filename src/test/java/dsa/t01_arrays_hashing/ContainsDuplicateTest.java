package dsa.t01_arrays_hashing;

import static dsa.t01_arrays_hashing.ContainsDuplicate.containsDuplicate;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContainsDuplicateTest {

    @Test
    void repeatedFarApart() {
        assertTrue(containsDuplicate(new int[] {1, 2, 3, 1}));
    }

    @Test
    void repeatedNextToEachOther() {
        assertTrue(containsDuplicate(new int[] {4, 4}));
    }

    @Test
    void allDifferent() {
        assertFalse(containsDuplicate(new int[] {1, 2, 3}));
    }

    @Test
    void singleNumber() {
        assertFalse(containsDuplicate(new int[] {1}));
    }

    @Test
    void emptyArray() {
        assertFalse(containsDuplicate(new int[] {}));
    }

    @Test
    void minusOneIsNotOne() {
        assertFalse(containsDuplicate(new int[] {1, -1}));
    }
}
