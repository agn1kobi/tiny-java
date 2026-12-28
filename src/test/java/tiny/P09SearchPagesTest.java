package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P09SearchPages.searchPages;

import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

class P09SearchPagesTest {

    private static final Map<String, String> PAGES = Map.of(
            "/cats", "The cat sat. The cat slept.",
            "/pets", "A cat, a dog and a bird.",
            "/dogs", "My DOG sat");

    @Test
    void oneWord() {
        assertEquals(Set.of("/pets", "/dogs"), searchPages(PAGES, "dog"));
    }

    @Test
    void allWordsMustBeOnThePage() {
        assertEquals(Set.of("/pets"), searchPages(PAGES, "dog cat"));
    }

    @Test
    void orderDoesNotMatter() {
        assertEquals(Set.of("/cats"), searchPages(PAGES, "slept the cat"));
    }

    @Test
    void ignoresCaseAndPunctuation() {
        assertEquals(Set.of("/pets"), searchPages(PAGES, "BIRD, Dog."));
    }

    @Test
    void oneMissingWordMeansNoMatch() {
        assertEquals(Set.of(), searchPages(PAGES, "cat fish"));
    }

    @Test
    void wholeWordsOnly() {
        assertEquals(Set.of(), searchPages(PAGES, "ca"));
    }

    @Test
    void emptyQuery() {
        assertEquals(Set.of(), searchPages(PAGES, ""));
    }

    @Test
    void queryWithOnlySeparators() {
        assertEquals(Set.of(), searchPages(PAGES, " , "));
    }
}
