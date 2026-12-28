package dsa.t01_arrays_hashing;

import java.util.HashMap;
import java.util.Map;

/*
 * [easy] Find two numbers that add up to the target.
 *
 * Return the indexes of the two numbers, smallest index first.
 * There is always exactly one answer. You can't use the same index twice.
 *
 *   [2, 7, 11, 15], target 9  gives [0, 1]
 *   [3, 3], target 6          gives [0, 1]
 *
 * When it is green: can you do it with one loop instead of two?
 */
public class TwoSum {

    // Given ___, I need to find ___, so I will ___.

    public static int[] twoSum(int[] numbers, int target) {

        HashMap<Integer, Integer> valueToIndex = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int match = target - numbers[i];
            if (valueToIndex.get(match) != null) {

                return new int[]{valueToIndex.get(match), i};
            }

            valueToIndex.putIfAbsent(numbers[i], i);
        }

        return new int[]{0, 0};
    }
}
