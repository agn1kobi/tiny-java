package dsa.t02_strings;

import static dsa.t02_strings.ValidAnagram.isAnagram;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidAnagramTest {

    @Test
    void reordered() {
        assertTrue(isAnagram("listen", "silent"));
    }

    @Test
    void differentLetters() {
        assertFalse(isAnagram("rat", "car"));
    }

    @Test
    void differentLengths() {
        assertFalse(isAnagram("ab", "abb"));
    }

    @Test
    void sameLettersDifferentCounts() {
        assertFalse(isAnagram("aacc", "ccac"));
    }

    @Test
    void sameWord() {
        assertTrue(isAnagram("cat", "cat"));
    }

    @Test
    void bothEmpty() {
        assertTrue(isAnagram("", ""));
    }
}
