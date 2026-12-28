package tiny;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static tiny.P01ContainsWord.containsWord;

import org.junit.jupiter.api.Test;

class P01ContainsWordTest {

    @Test
    void findsAWordInTheMiddle() {
        assertTrue(containsWord("The cat sat", "cat"));
    }

    @Test
    void ignoresCaseInTheText() {
        assertTrue(containsWord("The CAT sat", "cat"));
    }

    @Test
    void ignoresCaseInTheWord() {
        assertTrue(containsWord("The cat sat", "CAT"));
    }

    @Test
    void findsTheFirstWord() {
        assertTrue(containsWord("The cat sat", "the"));
    }

    @Test
    void findsTheLastWord() {
        assertTrue(containsWord("The cat sat", "sat"));
    }

    @Test
    void doesNotMatchPartOfALongerWord() {
        assertFalse(containsWord("concatenate this", "cat"));
    }

    @Test
    void saysNoWhenTheWordIsMissing() {
        assertFalse(containsWord("The cat sat", "dog"));
    }
}
