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

        int write = 0;
        for (int read = 0; read < numbers.length; read++) {
            if (numbers[read] != 0) {
                numbers[write] = numbers[read];
                write++;
            }
        }

        for (int i = write; i < numbers.length; i++) {
            numbers[i] = 0;
        }
    }
}
