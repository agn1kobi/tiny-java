package dsa.t05_linked_lists;

import static dsa.t05_linked_lists.MergeSortedLists.merge;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class MergeSortedListsTest {

    @Test
    void mixed() {
        assertEquals(List.of(1, 1, 2, 3, 4), ListNode.toList(merge(ListNode.of(1, 2, 4), ListNode.of(1, 3))));
    }

    @Test
    void secondListIsAllSmaller() {
        assertEquals(List.of(1, 2, 8, 9), ListNode.toList(merge(ListNode.of(8, 9), ListNode.of(1, 2))));
    }

    @Test
    void firstListIsEmpty() {
        assertEquals(List.of(1, 2), ListNode.toList(merge(null, ListNode.of(1, 2))));
    }

    @Test
    void secondListIsEmpty() {
        assertEquals(List.of(1, 2), ListNode.toList(merge(ListNode.of(1, 2), null)));
    }

    @Test
    void bothEmpty() {
        assertEquals(List.of(), ListNode.toList(merge(null, null)));
    }
}
