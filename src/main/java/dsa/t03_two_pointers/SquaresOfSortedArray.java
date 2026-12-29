package dsa.t03_two_pointers;

/*
 * [easy] Square every number and return the squares in sorted order.
 *
 * The input is sorted from small to large, and can contain negative numbers.
 * Return a new array.
 *
 *   [-4, -1, 0, 3, 10]  gives [0, 1, 9, 16, 100]
 *
 * When it is green: can you do it without sorting?
 */
public class SquaresOfSortedArray {

    // Given ___, I need to find ___, so I will ___.

    public static int[] sortedSquares(int[] numbers) {

        int[] result = new int[numbers.length];
        int index = numbers.length - 1;
        int left = 0;
        int right = numbers.length - 1;
        while (left <= right) {
            int a = numbers[left] * numbers[left];
            int b = numbers[right] * numbers[right];
            if (a > b) {
                left++;
            } else {
                right--;
            }

            result[index--] = Math.max(a, b);
        }

        return result;
    }
}
