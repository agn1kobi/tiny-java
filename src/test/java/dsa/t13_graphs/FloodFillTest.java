package dsa.t13_graphs;

import static dsa.t13_graphs.FloodFill.floodFill;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class FloodFillTest {

    @Test
    void fillsTheConnectedArea() {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        assertArrayEquals(new int[][] {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}}, floodFill(image, 1, 1, 2));
    }

    @Test
    void newColourIsTheSame() {
        int[][] image = {{1, 1}, {1, 0}};
        assertArrayEquals(new int[][] {{1, 1}, {1, 0}}, floodFill(image, 0, 0, 1));
    }

    @Test
    void onlyTheStartCell() {
        int[][] image = {{0, 1}, {1, 0}};
        assertArrayEquals(new int[][] {{5, 1}, {1, 0}}, floodFill(image, 0, 0, 5));
    }

    @Test
    void goesRoundACorner() {
        int[][] image = {{3, 3, 3}, {0, 0, 3}, {3, 0, 3}};
        assertArrayEquals(new int[][] {{4, 4, 4}, {0, 0, 4}, {3, 0, 4}}, floodFill(image, 0, 0, 4));
    }

    @Test
    void singleCell() {
        assertArrayEquals(new int[][] {{9}}, floodFill(new int[][] {{1}}, 0, 0, 9));
    }
}
