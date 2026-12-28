package dsa.t02_strings;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PrefixFinderTest {

    static final List<PrefixFinder> FINDERS =
            List.of(new StartsWithShrinking(), new SortFirst(), new Vertical());

    static final List<Arguments> CASES = List.of(
            Arguments.of(List.of("flower", "flow", "flight"), "fl"),
            Arguments.of(List.of("dog", "car"), ""),
            Arguments.of(List.of("solo"), "solo"),
            Arguments.of(List.of("abc", "ab", "abd"), "ab"),
            Arguments.of(List.of("flower", "flow"), "flow"),
            Arguments.of(List.of("flow", "flower"), "flow"),
            Arguments.of(List.of("abc", ""), ""),
            Arguments.of(List.of("", "abc"), ""),
            Arguments.of(List.of("xa", "ya"), ""),
            Arguments.of(List.of("same", "same", "same"), "same"));

    static Stream<Arguments> everyFinderOnEveryCase() {
        List<Arguments> all = new ArrayList<>();
        for (PrefixFinder finder : FINDERS) {
            for (Arguments c : CASES) {
                all.add(Arguments.of(finder.getClass().getSimpleName(), finder, c.get()[0], c.get()[1]));
            }
        }
        return all.stream();
    }

    @ParameterizedTest(name = "{0}: {2} gives \"{3}\"")
    @MethodSource("everyFinderOnEveryCase")
    void findsTheLongestCommonPrefix(String name, PrefixFinder finder, List<String> words, String expected) {
        assertEquals(expected, finder.longestCommonPrefix(words));
    }
}
