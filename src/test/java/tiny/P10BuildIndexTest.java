package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P10BuildIndex.buildIndex;

import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

class P10BuildIndexTest {

    @Test
    void onePage() {
        assertEquals(
                Map.of("red", Set.of("/a"), "car", Set.of("/a")),
                buildIndex(Map.of("/a", "Red car")));
    }

    @Test
    void sharedWordPointsToBothPages() {
        assertEquals(
                Map.of("red", Set.of("/a", "/b"), "car", Set.of("/a"), "bike", Set.of("/b")),
                buildIndex(Map.of("/a", "Red car", "/b", "red, red bike.")));
    }

    @Test
    void pageWithNoWords() {
        assertEquals(Map.of(), buildIndex(Map.of("/a", " . ")));
    }

    @Test
    void noPages() {
        assertEquals(Map.of(), buildIndex(Map.of()));
    }
}
