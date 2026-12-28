package dsa.t01_arrays_hashing;

import java.util.HashMap;
import java.util.Map;

/*
 * [easy] Does any number appear more than once?
 *
 * The array can be empty.
 *
 *   [1, 2, 3, 1]  gives true
 *   [1, 2, 3]     gives false
 */
public class ContainsDuplicate {

    // Given ___, I need to find ___, so I will ___.

    public static boolean containsDuplicate(int[] numbers) {

        Map<Integer, Integer> count = new HashMap<>();
        for (int number : numbers) {
            count.merge(number, 1, Integer::sum);
        }

        return count.values().stream().anyMatch(c -> c > 1);
    }
}
