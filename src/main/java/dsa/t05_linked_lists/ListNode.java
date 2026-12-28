package dsa.t05_linked_lists;

import java.util.ArrayList;
import java.util.List;

/* Already done for you: one node of a linked list, with helpers the tests use. */
public class ListNode {

    public int value;
    public ListNode next;

    public ListNode(int value) {
        this.value = value;
    }

    /* ListNode.of(1, 2, 3) builds 1 -> 2 -> 3 and returns the first node. */
    public static ListNode of(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            ListNode node = new ListNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static List<Integer> toList(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            if (values.size() == 1_000) {
                throw new IllegalStateException("This list goes round in a loop: " + values.subList(0, 10) + "...");
            }
            values.add(node.value);
        }
        return values;
    }
}
