package dsa.t04_stacks;

import static dsa.t04_stacks.DailyTemperatures.daysUntilWarmer;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class DailyTemperaturesTest {

    @Test
    void mixedWeek() {
        assertArrayEquals(new int[] {1, 1, 4, 2, 1, 1, 0, 0}, daysUntilWarmer(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
    }

    @Test
    void warmerEveryDay() {
        assertArrayEquals(new int[] {1, 1, 0}, daysUntilWarmer(new int[] {30, 40, 50}));
    }

    @Test
    void colderEveryDay() {
        assertArrayEquals(new int[] {0, 0, 0}, daysUntilWarmer(new int[] {50, 40, 30}));
    }

    @Test
    void sameTemperatureIsNotWarmer() {
        assertArrayEquals(new int[] {2, 1, 0}, daysUntilWarmer(new int[] {30, 30, 31}));
    }

    @Test
    void singleDay() {
        assertArrayEquals(new int[] {0}, daysUntilWarmer(new int[] {20}));
    }
}
