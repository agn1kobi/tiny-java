package dsa.t05_linked_lists;

/*
 * [medium] Remove the n-th node, counting from the end.
 *
 * n = 1 means the last node. n is always between 1 and the length of the list.
 * Return the first node of the list that's left, or null if nothing is left.
 *
 *   1 -> 2 -> 3 -> 4 -> 5, n = 2  gives 1 -> 2 -> 3 -> 5
 *   1, n = 1                      gives an empty list
 *
 * When it is green: can you do it by walking through the list only once?
 */
public class RemoveNthFromEnd {

    // Given ___, I need to find ___, so I will ___.

    public static ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode invalid = dummy;
        ListNode cur = dummy;
        for (int i = 0; i < n; i++) {
            cur = cur.next;
        }

        while (cur.next != null) {
            cur = cur.next;
            invalid = invalid.next;
        }

        invalid.next = invalid.next.next;

        return dummy.next;
    }
}
