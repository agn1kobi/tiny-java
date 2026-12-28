package dsa.t05_linked_lists;

import static dsa.t05_linked_lists.ReverseList.reverse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReverseListTest {

    @Test
    void threeNodes() {
        assertEquals(List.of(3, 2, 1), ListNode.toList(reverse(ListNode.of(1, 2, 3))));
    }

    @Test
    void twoNodes() {
        assertEquals(List.of(2, 1), ListNode.toList(reverse(ListNode.of(1, 2))));
    }

    @Test
    void oneNode() {
        assertEquals(List.of(1), ListNode.toList(reverse(ListNode.of(1))));
    }

    @Test
    void emptyList() {
        assertNull(reverse(null));
    }
}
