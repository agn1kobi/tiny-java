package tiny;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Problem 7. Count every word.
 *
 * Given a list of words, return a map from each word to how often it appears.
 * The words are already clean and lower case. The list can be empty.
 *
 *   [go, stop, go]  gives {go=2, stop=1}
 *   []              gives {}
 */
public class P07WordCounts {

    // Given ___, I need to find ___, so I will ___.

    public static Map<String, Integer> wordCounts(List<String> words) {

        Map<String, Integer> results = new HashMap<>();
        for(String word: words) {
            results.merge(word, 1, Integer::sum);
        }

        return results;
    }
}
