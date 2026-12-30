package dsa.t06_binary_search;

/*
 * [medium] Find the target in a sorted array that was rotated.
 *
 * Rotated means a piece was cut off the front and put at the back:
 * [0, 1, 2, 4, 5] can become [4, 5, 0, 1, 2]. It may also be rotated by nothing.
 * All numbers are different. Return the index of the target, or -1.
 * Don't check every number.
 *
 *   [4, 5, 6, 7, 0, 1, 2], target 0  gives 4
 *   [4, 5, 6, 7, 0, 1, 2], target 3  gives -1
 */
public class SearchRotatedArray {

    // Given ___, I need to find ___, so I will ___.

    public static int searchRotated(int[] numbers, int target) {

        int low = 0;
        int mid = numbers.length / 2;
        int high = numbers.length - 1;
        while (low <= high) {
            if (numbers[mid] == target) {

                return mid;
            }

            if (numbers[mid] >= numbers[low]) {
                if (target >= numbers[low] && target < numbers[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > numbers[mid] && target <= numbers[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            mid = (low + high) / 2;
        }

        return -1;
    }
}
