package dsa.t02_strings;

import static dsa.t02_strings.StringToInteger.toInteger;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StringToIntegerTest {

    @Test
    void plainNumber() {
        assertEquals(42, toInteger("42"));
    }

    @Test
    void negativeWithSpacesAndWords() {
        assertEquals(-7, toInteger("   -7 apples"));
    }

    @Test
    void plusSign() {
        assertEquals(5, toInteger("+5"));
    }

    @Test
    void wordsFirst() {
        assertEquals(0, toInteger("apples 7"));
    }

    @Test
    void twoSigns() {
        assertEquals(0, toInteger("+-3"));
    }

    @Test
    void leadingZeros() {
        assertEquals(12, toInteger("0012"));
    }

    @Test
    void stopsAtTheFullStop() {
        assertEquals(3, toInteger("3.99"));
    }

    @Test
    void emptyText() {
        assertEquals(0, toInteger(""));
    }

    @Test
    void onlyASign() {
        assertEquals(0, toInteger("-"));
    }

    @Test
    void tooBig() {
        assertEquals(Integer.MAX_VALUE, toInteger("99999999999999999999"));
    }

    @Test
    void tooSmall() {
        assertEquals(Integer.MIN_VALUE, toInteger("-99999999999999999999"));
    }

    @Test
    void largestInt() {
        assertEquals(Integer.MAX_VALUE, toInteger("2147483647"));
    }

    @Test
    void smallestInt() {
        assertEquals(Integer.MIN_VALUE, toInteger("-2147483648"));
    }
}
