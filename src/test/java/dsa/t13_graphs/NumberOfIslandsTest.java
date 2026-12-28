package dsa.t13_graphs;

import static dsa.t13_graphs.NumberOfIslands.countIslands;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NumberOfIslandsTest {

    @Test
    void twoIslands() {
        assertEquals(2, countIslands(new int[][] {{1, 1, 0, 0}, {1, 0, 0, 1}, {0, 0, 0, 1}}));
    }

    @Test
    void diagonalIsSeparate() {
        assertEquals(2, countIslands(new int[][] {{1, 0}, {0, 1}}));
    }

    @Test
    void allLand() {
        assertEquals(1, countIslands(new int[][] {{1, 1}, {1, 1}}));
    }

    @Test
    void allWater() {
        assertEquals(0, countIslands(new int[][] {{0, 0}, {0, 0}}));
    }

    @Test
    void islandWithABend() {
        assertEquals(1, countIslands(new int[][] {{1, 1, 1}, {0, 0, 1}, {1, 1, 1}}));
    }

    @Test
    void singleRow() {
        assertEquals(3, countIslands(new int[][] {{1, 0, 1, 0, 1}}));
    }
}
