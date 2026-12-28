package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P06SplitWords.splitWords;

import java.util.List;
import org.junit.jupiter.api.Test;

class P06SplitWordsTest {

    @Test
    void singleSpaces() {
        assertEquals(List.of("the", "cat", "sat"), splitWords("the cat sat"));
    }

    @Test
    void lowerCasesTheWords() {
        assertEquals(List.of("the", "cat"), splitWords("The CAT"));
    }

    @Test
    void commaAndFullStop() {
        assertEquals(List.of("hello", "world"), splitWords("Hello, World."));
    }

    @Test
    void severalSeparatorsInARow() {
        assertEquals(List.of("one", "two"), splitWords("one,,  two..."));
    }

    @Test
    void separatorAtTheStart() {
        assertEquals(List.of("one", "two"), splitWords("  one two"));
    }

    @Test
    void keepsRepeatedWords() {
        assertEquals(List.of("go", "go"), splitWords("go go"));
    }

    @Test
    void emptyText() {
        assertEquals(List.of(), splitWords(""));
    }

    @Test
    void onlySeparators() {
        assertEquals(List.of(), splitWords(" ., "));
    }
}
