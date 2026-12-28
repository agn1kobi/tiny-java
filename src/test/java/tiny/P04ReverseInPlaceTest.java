package tiny;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static tiny.P04ReverseInPlace.reverseInPlace;

import org.junit.jupiter.api.Test;

class P04ReverseInPlaceTest {

    @Test
    void evenLength() {
        int[] numbers = {1, 2, 3, 4};
        reverseInPlace(numbers);
        assertArrayEquals(new int[] {4, 3, 2, 1}, numbers);
    }

    @Test
    void oddLength() {
        int[] numbers = {1, 2, 3};
        reverseInPlace(numbers);
        assertArrayEquals(new int[] {3, 2, 1}, numbers);
    }

    @Test
    void twoNumbers() {
        int[] numbers = {7, 8};
        reverseInPlace(numbers);
        assertArrayEquals(new int[] {8, 7}, numbers);
    }

    @Test
    void singleNumber() {
        int[] numbers = {5};
        reverseInPlace(numbers);
        assertArrayEquals(new int[] {5}, numbers);
    }

    @Test
    void emptyArray() {
        int[] numbers = {};
        reverseInPlace(numbers);
        assertArrayEquals(new int[] {}, numbers);
    }
}
