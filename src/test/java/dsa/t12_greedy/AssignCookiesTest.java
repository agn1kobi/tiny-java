package dsa.t12_greedy;

import static dsa.t12_greedy.AssignCookies.happyChildren;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AssignCookiesTest {

    @Test
    void notEnoughBigCookies() {
        assertEquals(1, happyChildren(new int[] {1, 2, 3}, new int[] {1, 1}));
    }

    @Test
    void moreThanEnough() {
        assertEquals(2, happyChildren(new int[] {1, 2}, new int[] {1, 2, 3}));
    }

    @Test
    void notSorted() {
        assertEquals(2, happyChildren(new int[] {5, 1, 9}, new int[] {6, 2}));
    }

    @Test
    void smallCookieIsSkipped() {
        assertEquals(1, happyChildren(new int[] {3}, new int[] {1, 2, 3}));
    }

    @Test
    void allTooSmall() {
        assertEquals(0, happyChildren(new int[] {4, 5}, new int[] {1, 2}));
    }

    @Test
    void noCookies() {
        assertEquals(0, happyChildren(new int[] {1}, new int[] {}));
    }
}
