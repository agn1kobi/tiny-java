package dsa.t05_linked_lists;

/*
 * [easy] Reverse a linked list.
 *
 * You get the first node. Return the first node of the reversed list.
 * An empty list is null.
 *
 *   1 -> 2 -> 3  becomes 3 -> 2 -> 1
 */
public class ReverseList {

    // Given ___, I need to find ___, so I will ___.

    public static ListNode reverse(ListNode head) {

        ListNode cur = head;
        ListNode prev = null;
        while (cur != null) {
            ListNode temp = cur.next;
            cur.next = prev;
            prev = cur;
            cur = temp;
        }

        return prev;
    }
}
