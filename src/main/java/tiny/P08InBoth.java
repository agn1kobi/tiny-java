package tiny;

import java.util.HashSet;
import java.util.Set;

/*
 * Problem 8. Which items are in both sets?
 *
 * Return a new set. Leave the two given sets unchanged. Either set can be empty.
 *
 *   {a, b, c} and {b, c, d}  gives {b, c}
 *   {a} and {b}              gives {}
 */
public class P08InBoth {

    // Given ___, I need to find ___, so I will ___.

    public static Set<String> inBoth(Set<String> first, Set<String> second) {

        Set<String> result = new HashSet<>(Set.copyOf(first));
        result.retainAll(second);

        return result;
    }
}
