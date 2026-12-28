package dsa.t16_dp_2d;

import static dsa.t16_dp_2d.PascalsTriangle.pascalsTriangle;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class PascalsTriangleTest {

    @Test
    void oneRow() {
        assertEquals(List.of(List.of(1)), pascalsTriangle(1));
    }

    @Test
    void twoRows() {
        assertEquals(List.of(List.of(1), List.of(1, 1)), pascalsTriangle(2));
    }

    @Test
    void fourRows() {
        assertEquals(List.of(List.of(1), List.of(1, 1), List.of(1, 2, 1), List.of(1, 3, 3, 1)), pascalsTriangle(4));
    }

    @Test
    void seventhRow() {
        assertEquals(List.of(1, 6, 15, 20, 15, 6, 1), pascalsTriangle(7).get(6));
    }
}
