package dsa.t06_binary_search;

/*
 * [easy] Where is the target, or where would it go?
 *
 * The array is sorted and all numbers are different. If the target is there, return its
 * index. If not, return the index where you would insert it to keep the array sorted.
 *
 *   [1, 3, 5, 6], target 5  gives 2
 *   [1, 3, 5, 6], target 2  gives 1
 *   [1, 3, 5, 6], target 7  gives 4
 */
public class SearchInsertPosition {

    // Given ___, I need to find ___, so I will ___.

    public static int searchInsert(int[] numbers, int target) {

        int low = 0;
        int mid = numbers.length / 2;
        int high = numbers.length - 1;
        while (low <= high) {
            if (numbers[mid] == target) {

                return mid;
            }

            if (numbers[mid] < target) {
                low = mid + 1;
            } else if (numbers[mid] > target) {
                high = mid - 1;
            }

            mid = (low + high) / 2;
        }

        return low;
    }
}
