package tiny;

/*
 * Problem 4. Reverse the array in place.
 *
 * Change the given array itself. Do not create a second array.
 * An empty array stays empty.
 *
 *   [1, 2, 3, 4]  becomes [4, 3, 2, 1]
 *   [1, 2, 3]     becomes [3, 2, 1]
 */
public class P04ReverseInPlace {

    // Given ___, I need to find ___, so I will ___.

    public static void reverseInPlace(int[] numbers) {

        for (int i = 0; i < numbers.length/2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - i - 1];
            numbers[numbers.length - i - 1] = temp;
        }
    }
}
