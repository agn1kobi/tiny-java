package dsa.t07_sliding_window;

import static dsa.t07_sliding_window.LongestUniqueSubstring.longestUnique;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LongestUniqueSubstringTest {

    @Test
    void atTheStart() {
        assertEquals(3, longestUnique("abcabcbb"));
    }

    @Test
    void inTheMiddle() {
        assertEquals(3, longestUnique("pwwkew"));
    }

    @Test
    void allTheSame() {
        assertEquals(1, longestUnique("bbbb"));
    }

    @Test
    void allDifferent() {
        assertEquals(4, longestUnique("abcd"));
    }

    @Test
    void repeatFromLongAgo() {
        assertEquals(2, longestUnique("abba"));
    }

    @Test
    void keepsPartOfTheOldStretch() {
        assertEquals(3, longestUnique("dvdf"));
    }

    @Test
    void spacesCount() {
        assertEquals(3, longestUnique("a b a"));
    }

    @Test
    void emptyText() {
        assertEquals(0, longestUnique(""));
    }
}
