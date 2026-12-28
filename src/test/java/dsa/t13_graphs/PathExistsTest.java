package dsa.t13_graphs;

import static dsa.t13_graphs.PathExists.pathExists;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PathExistsTest {

    @Test
    void throughAnotherPlace() {
        assertTrue(pathExists(3, new int[][] {{0, 1}, {1, 2}}, 0, 2));
    }

    @Test
    void separateGroups() {
        assertFalse(pathExists(4, new int[][] {{0, 1}, {2, 3}}, 0, 3));
    }

    @Test
    void roadsWorkBothWays() {
        assertTrue(pathExists(3, new int[][] {{0, 1}, {1, 2}}, 2, 0));
    }

    @Test
    void roadsInACircle() {
        assertFalse(pathExists(4, new int[][] {{0, 1}, {1, 2}, {2, 0}}, 0, 3));
    }

    @Test
    void startIsTheEnd() {
        assertTrue(pathExists(1, new int[][] {}, 0, 0));
    }

    @Test
    void noRoads() {
        assertFalse(pathExists(2, new int[][] {}, 0, 1));
    }
}
