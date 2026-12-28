package dsa.t03_two_pointers;

import static dsa.t03_two_pointers.ValidPalindrome.isPalindrome;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidPalindromeTest {

    @Test
    void sentence() {
        assertTrue(isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void notAPalindrome() {
        assertFalse(isPalindrome("race a car"));
    }

    @Test
    void evenLength() {
        assertTrue(isPalindrome("abba"));
    }

    @Test
    void digitsCount() {
        assertFalse(isPalindrome("0P"));
    }

    @Test
    void emptyText() {
        assertTrue(isPalindrome(""));
    }

    @Test
    void onlyPunctuation() {
        assertTrue(isPalindrome(" ,. "));
    }

    @Test
    void punctuationOnOneSide() {
        assertTrue(isPalindrome("...aba"));
    }
}
