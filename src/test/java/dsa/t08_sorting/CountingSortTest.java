package dsa.t08_sorting;

import static dsa.t08_sorting.CountingSort.sortGrades;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class CountingSortTest {

    @Test
    void mixed() {
        assertArrayEquals(new int[] {0, 6, 7, 7, 10}, sortGrades(new int[] {7, 10, 6, 7, 0}));
    }

    @Test
    void lowestAndHighest() {
        assertArrayEquals(new int[] {0, 0, 10, 10}, sortGrades(new int[] {10, 0, 10, 0}));
    }

    @Test
    void allTheSame() {
        assertArrayEquals(new int[] {8, 8, 8}, sortGrades(new int[] {8, 8, 8}));
    }

    @Test
    void singleGrade() {
        assertArrayEquals(new int[] {5}, sortGrades(new int[] {5}));
    }

    @Test
    void noGrades() {
        assertArrayEquals(new int[] {}, sortGrades(new int[] {}));
    }
}
