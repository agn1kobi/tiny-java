package dsa.t04_stacks;

import static dsa.t04_stacks.ValidParentheses.isValid;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidParenthesesTest {

    @Test
    void onePair() {
        assertTrue(isValid("()"));
    }

    @Test
    void pairsNextToEachOther() {
        assertTrue(isValid("()[]{}"));
    }

    @Test
    void nested() {
        assertTrue(isValid("([{}])"));
    }

    @Test
    void crossed() {
        assertFalse(isValid("([)]"));
    }

    @Test
    void neverClosed() {
        assertFalse(isValid("(("));
    }

    @Test
    void closedBeforeOpened() {
        assertFalse(isValid(")("));
    }

    @Test
    void wrongKind() {
        assertFalse(isValid("(]"));
    }

    @Test
    void extraCloser() {
        assertFalse(isValid("())"));
    }

    @Test
    void wrongCloserInside() {
        assertFalse(isValid("(])"));
    }

    @Test
    void emptyText() {
        assertTrue(isValid(""));
    }
}
