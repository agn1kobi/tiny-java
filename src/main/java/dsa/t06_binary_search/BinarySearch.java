package dsa.t06_binary_search;

/*
 * [easy] Find the target in a sorted array.
 *
 * Return its index, or -1 if it isn't there. All numbers are different.
 * Don't check every number: with 1,000 numbers you should need about 10 looks.
 *
 *   [-1, 0, 3, 5, 9, 12], target 9  gives 4
 *   [-1, 0, 3, 5, 9, 12], target 2  gives -1
 */
public class BinarySearch {

    // Given ___, I need to find ___, so I will ___.

    public static int search(int[] numbers, int target) {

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

        return -1;
    }
}
