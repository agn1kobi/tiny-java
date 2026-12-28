package dsa.t14_backtracking;

import static dsa.t14_backtracking.Subsets.subsets;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubsetsTest {

    @Test
    void twoNumbers() {
        assertEquals(sorted(List.of(List.of(), List.of(1), List.of(2), List.of(1, 2))), sorted(subsets(new int[] {1, 2})));
    }

    @Test
    void threeNumbers() {
        assertEquals(
                sorted(List.of(
                        List.of(), List.of(1), List.of(2), List.of(3),
                        List.of(1, 2), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3))),
                sorted(subsets(new int[] {1, 2, 3})));
    }

    @Test
    void oneNumber() {
        assertEquals(sorted(List.of(List.of(), List.of(5))), sorted(subsets(new int[] {5})));
    }

    @Test
    void noNumbers() {
        assertEquals(sorted(List.of(List.of())), sorted(subsets(new int[] {})));
    }

    private static List<String> sorted(List<List<Integer>> lists) {
        return lists.stream().map(list -> list.stream().sorted().toList().toString()).sorted().toList();
    }
}
