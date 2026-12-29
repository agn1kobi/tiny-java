package dsa.t05_linked_lists;

/*
 * [easy] Merge two sorted linked lists into one sorted list.
 *
 * Either list can be empty (null).
 *
 *   1 -> 2 -> 4 and 1 -> 3  gives 1 -> 1 -> 2 -> 3 -> 4
 */
public class MergeSortedLists {

    // Given ___, I need to find ___, so I will ___.

    public static ListNode merge(ListNode first, ListNode second) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (first != null && second != null) {
            if (first.value < second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }

            tail = tail.next;
        }

        tail.next = first != null ? first : second;

        return dummy.next;
    }
}
