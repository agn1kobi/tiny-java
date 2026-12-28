package dsa.t02_strings;

import static dsa.t02_strings.LongestCommonPrefix.longestCommonPrefix;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class LongestCommonPrefixTest {

    @Test
    void sharedStart() {
        assertEquals("fl", longestCommonPrefix(List.of("flower", "flow", "flight")));
    }

    @Test
    void nothingShared() {
        assertEquals("", longestCommonPrefix(List.of("dog", "car")));
    }

    @Test
    void oneWord() {
        assertEquals("solo", longestCommonPrefix(List.of("solo")));
    }

    @Test
    void oneWordIsTheWholePrefix() {
        assertEquals("ab", longestCommonPrefix(List.of("abc", "ab", "abd")));
    }

    @Test
    void shorterWordIsThePrefixOfTheFirst() {
        assertEquals("flow", longestCommonPrefix(List.of("flower", "flow")));
    }

    @Test
    void containsAnEmptyWord() {
        assertEquals("", longestCommonPrefix(List.of("abc", "")));
    }

    @Test
    void sharedLetterLaterDoesNotCount() {
        assertEquals("", longestCommonPrefix(List.of("xa", "ya")));
    }
}
