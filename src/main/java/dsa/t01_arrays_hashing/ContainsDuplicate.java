package dsa.t01_arrays_hashing;

import java.util.HashSet;
import java.util.Set;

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

        Set<Integer> integerSet = new HashSet<>();
        for (int number : numbers) {
            if (!integerSet.add(number)) {

                return true;
            }
        }

        return false;
    }
}
