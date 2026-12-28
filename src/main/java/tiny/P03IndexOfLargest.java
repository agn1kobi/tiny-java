package tiny;

/*
 * Problem 3. Where is the largest number?
 *
 * Return the index (not the value) of the largest number.
 * If the largest number appears more than once, return the first index.
 * The array has at least one number. Numbers can be negative.
 *
 *   [3, 9, 4]   gives 1
 *   [5, 5, 2]   gives 0
 *   [-7, -2]    gives 1
 */
public class P03IndexOfLargest {

    // Given ___, I need to find ___, so I will ___.

    public static int indexOfLargest(int[] numbers) {

        int biggestNumber = Integer.MIN_VALUE;
        int result = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > biggestNumber) {
                biggestNumber = numbers[i];
                result = i;
            }
        }

        return result;
    }
}
