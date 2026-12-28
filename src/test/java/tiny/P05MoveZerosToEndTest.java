package tiny;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static tiny.P05MoveZerosToEnd.moveZerosToEnd;

import org.junit.jupiter.api.Test;

class P05MoveZerosToEndTest {

    @Test
    void oneZeroInTheMiddle() {
        int[] numbers = {4, 0, 5};
        moveZerosToEnd(numbers);
        assertArrayEquals(new int[] {4, 5, 0}, numbers);
    }

    @Test
    void severalZeros() {
        int[] numbers = {0, 1, 0, 3, 12};
        moveZerosToEnd(numbers);
        assertArrayEquals(new int[] {1, 3, 12, 0, 0}, numbers);
    }

    @Test
    void zerosNextToEachOther() {
        int[] numbers = {0, 0, 1};
        moveZerosToEnd(numbers);
        assertArrayEquals(new int[] {1, 0, 0}, numbers);
    }

    @Test
    void noZeros() {
        int[] numbers = {1, 2, 3};
        moveZerosToEnd(numbers);
        assertArrayEquals(new int[] {1, 2, 3}, numbers);
    }

    @Test
    void onlyZeros() {
        int[] numbers = {0, 0};
        moveZerosToEnd(numbers);
        assertArrayEquals(new int[] {0, 0}, numbers);
    }

    @Test
    void keepsNegativesAndOrder() {
        int[] numbers = {-1, 0, -3, 2};
        moveZerosToEnd(numbers);
        assertArrayEquals(new int[] {-1, -3, 2, 0}, numbers);
    }
}
