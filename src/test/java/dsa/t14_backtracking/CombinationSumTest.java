package dsa.t14_backtracking;

import static dsa.t14_backtracking.CombinationSum.combinationSum;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class CombinationSumTest {

    @Test
    void twoWays() {
        assertEquals(sorted(List.of(List.of(2, 2, 3), List.of(7))), sorted(combinationSum(new int[] {2, 3, 6, 7}, 7)));
    }

    @Test
    void threeWays() {
        assertEquals(sorted(List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5))), sorted(combinationSum(new int[] {2, 3, 5}, 8)));
    }

    @Test
    void impossible() {
        assertEquals(sorted(List.of()), sorted(combinationSum(new int[] {2}, 1)));
    }

    @Test
    void sameNumberOnly() {
        assertEquals(sorted(List.of(List.of(1, 1, 1))), sorted(combinationSum(new int[] {1}, 3)));
    }

    @Test
    void notSorted() {
        assertEquals(sorted(List.of(List.of(2, 2, 3), List.of(7))), sorted(combinationSum(new int[] {7, 3, 2}, 7)));
    }

    private static List<String> sorted(List<List<Integer>> lists) {
        return lists.stream().map(list -> list.stream().sorted().toList().toString()).sorted().toList();
    }
}
