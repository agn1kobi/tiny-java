package dsa.t01_arrays_hashing;

import static dsa.t01_arrays_hashing.GroupAnagrams.groupAnagrams;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class GroupAnagramsTest {

    @Test
    void severalGroups() {
        assertGroups(
                List.of(List.of("ate", "eat", "tea"), List.of("nat", "tan"), List.of("bat")),
                groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
    }

    @Test
    void noAnagrams() {
        assertGroups(List.of(List.of("a"), List.of("b")), groupAnagrams(List.of("a", "b")));
    }

    @Test
    void sameLettersButDifferentCounts() {
        assertGroups(List.of(List.of("aab"), List.of("abb")), groupAnagrams(List.of("aab", "abb")));
    }

    @Test
    void sameWordTwice() {
        assertGroups(List.of(List.of("go", "go")), groupAnagrams(List.of("go", "go")));
    }

    @Test
    void emptyList() {
        assertGroups(List.of(), groupAnagrams(List.of()));
    }

    private static void assertGroups(List<List<String>> expected, List<List<String>> actual) {
        assertEquals(sorted(expected), sorted(actual));
    }

    private static List<String> sorted(List<List<String>> groups) {
        return groups.stream().map(group -> group.stream().sorted().toList().toString()).sorted().toList();
    }
}
