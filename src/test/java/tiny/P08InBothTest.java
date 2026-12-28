package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P08InBoth.inBoth;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class P08InBothTest {

    @Test
    void someShared() {
        assertEquals(Set.of("b", "c"), inBoth(Set.of("a", "b", "c"), Set.of("b", "c", "d")));
    }

    @Test
    void nothingShared() {
        assertEquals(Set.of(), inBoth(Set.of("a"), Set.of("b")));
    }

    @Test
    void everythingShared() {
        assertEquals(Set.of("a", "b"), inBoth(Set.of("a", "b"), Set.of("b", "a")));
    }

    @Test
    void oneSetEmpty() {
        assertEquals(Set.of(), inBoth(Set.of("a"), Set.of()));
    }

    @Test
    void leavesTheInputsAlone() {
        Set<String> first = new HashSet<>(Set.of("a", "b"));
        Set<String> second = new HashSet<>(Set.of("b", "c"));
        inBoth(first, second);
        assertEquals(Set.of("a", "b"), first);
        assertEquals(Set.of("b", "c"), second);
    }
}
