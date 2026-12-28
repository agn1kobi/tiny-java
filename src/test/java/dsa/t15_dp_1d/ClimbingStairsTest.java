package dsa.t15_dp_1d;

import static dsa.t15_dp_1d.ClimbingStairs.climbStairs;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class ClimbingStairsTest {

    @Test
    void oneStep() {
        assertEquals(1, climbStairs(1));
    }

    @Test
    void twoSteps() {
        assertEquals(2, climbStairs(2));
    }

    @Test
    void threeSteps() {
        assertEquals(3, climbStairs(3));
    }

    @Test
    void fiveSteps() {
        assertEquals(8, climbStairs(5));
    }

    @Test
    void manySteps() {
        int ways = assertTimeoutPreemptively(Duration.ofSeconds(1), () -> climbStairs(45));
        assertEquals(1_836_311_903, ways);
    }
}
