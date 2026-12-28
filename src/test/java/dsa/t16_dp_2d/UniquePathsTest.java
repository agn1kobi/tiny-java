package dsa.t16_dp_2d;

import static dsa.t16_dp_2d.UniquePaths.uniquePaths;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class UniquePathsTest {

    @Test
    void smallGrid() {
        assertEquals(3, uniquePaths(2, 3));
    }

    @Test
    void largerGrid() {
        assertEquals(28, uniquePaths(3, 7));
    }

    @Test
    void singleRow() {
        assertEquals(1, uniquePaths(1, 5));
    }

    @Test
    void singleColumn() {
        assertEquals(1, uniquePaths(5, 1));
    }

    @Test
    void singleCell() {
        assertEquals(1, uniquePaths(1, 1));
    }

    @Test
    void bigGrid() {
        int paths = assertTimeoutPreemptively(Duration.ofSeconds(1), () -> uniquePaths(17, 17));
        assertEquals(601_080_390, paths);
    }
}
