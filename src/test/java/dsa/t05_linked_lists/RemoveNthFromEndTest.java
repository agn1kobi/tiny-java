package dsa.t05_linked_lists;

import static dsa.t05_linked_lists.RemoveNthFromEnd.removeNthFromEnd;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemoveNthFromEndTest {

    @Test
    void fromTheMiddle() {
        assertEquals(List.of(1, 2, 3, 5), ListNode.toList(removeNthFromEnd(ListNode.of(1, 2, 3, 4, 5), 2)));
    }

    @Test
    void lastNode() {
        assertEquals(List.of(1, 2), ListNode.toList(removeNthFromEnd(ListNode.of(1, 2, 3), 1)));
    }

    @Test
    void firstNode() {
        assertEquals(List.of(2, 3), ListNode.toList(removeNthFromEnd(ListNode.of(1, 2, 3), 3)));
    }

    @Test
    void onlyNode() {
        assertEquals(List.of(), ListNode.toList(removeNthFromEnd(ListNode.of(1), 1)));
    }
}
