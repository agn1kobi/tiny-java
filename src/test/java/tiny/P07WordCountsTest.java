package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P07WordCounts.wordCounts;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class P07WordCountsTest {

    @Test
    void oneWord() {
        assertEquals(Map.of("go", 1), wordCounts(List.of("go")));
    }

    @Test
    void repeatedWord() {
        assertEquals(Map.of("go", 2, "stop", 1), wordCounts(List.of("go", "stop", "go")));
    }

    @Test
    void allDifferent() {
        assertEquals(Map.of("a", 1, "b", 1, "c", 1), wordCounts(List.of("a", "b", "c")));
    }

    @Test
    void emptyList() {
        assertEquals(Map.of(), wordCounts(List.of()));
    }
}
