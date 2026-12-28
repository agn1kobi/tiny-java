package dsa.t14_backtracking;

import static dsa.t14_backtracking.BinaryStrings.binaryStrings;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class BinaryStringsTest {

    @Test
    void lengthOne() {
        assertEquals(List.of("0", "1"), binaryStrings(1).stream().sorted().toList());
    }

    @Test
    void lengthTwo() {
        assertEquals(List.of("00", "01", "10", "11"), binaryStrings(2).stream().sorted().toList());
    }

    @Test
    void lengthThree() {
        assertEquals(List.of("000", "001", "010", "011", "100", "101", "110", "111"), binaryStrings(3).stream().sorted().toList());
    }

    @Test
    void lengthTen() {
        assertEquals(1024, binaryStrings(10).size());
        assertEquals(1024, binaryStrings(10).stream().distinct().count());
    }
}
