package dsa.t16_dp_2d;

import static dsa.t16_dp_2d.LongestCommonSubsequence.longestCommon;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class LongestCommonSubsequenceTest {

    @Test
    void skipsLetters() {
        assertEquals(3, longestCommon("abcde", "ace"));
    }

    @Test
    void sameWord() {
        assertEquals(3, longestCommon("abc", "abc"));
    }

    @Test
    void nothingShared() {
        assertEquals(0, longestCommon("abc", "def"));
    }

    @Test
    void orderMatters() {
        assertEquals(1, longestCommon("ab", "ba"));
    }

    @Test
    void skipsInBothWords() {
        assertEquals(4, longestCommon("aggtab", "gxtxayb"));
    }

    @Test
    void oneIsEmpty() {
        assertEquals(0, longestCommon("", "abc"));
    }

    @Test
    void repeatedLetters() {
        assertEquals(2, longestCommon("aaa", "aa"));
    }

    @Test
    void longWords() {
        String first = "ab".repeat(100);
        String second = "ba".repeat(100);
        int length = assertTimeoutPreemptively(Duration.ofSeconds(1), () -> longestCommon(first, second));
        assertEquals(199, length);
    }
}
