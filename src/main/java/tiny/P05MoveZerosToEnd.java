package tiny;

/*
 * Problem 5. Move every zero to the end, in place.
 *
 * The other numbers keep their order. Change the given array itself.
 *
 *   [0, 1, 0, 3, 12]  becomes [1, 3, 12, 0, 0]
 *   [4, 0, 5]         becomes [4, 5, 0]
 */
public class P05MoveZerosToEnd {

    // Given ___, I need to find ___, so I will ___.

    public static void moveZerosToEnd(int[] numbers) {

        int lastElementIndex = numbers.length - 1;
        for (int i = 0; i <= lastElementIndex; i++) {
            if(numbers[i] == 0) {
                for(int j = i; j < lastElementIndex; j++) {
                    numbers[j] = numbers[j + 1];
                }
                i--;
                numbers[lastElementIndex] = 0;
                lastElementIndex--;
            }
        }
    }
}
