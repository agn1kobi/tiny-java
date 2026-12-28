package dsa.t01_arrays_hashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * [medium] Group the words that are made of the same letters.
 *
 * Two words belong together if one is a reordering of the other.
 * Words are lower case. Each word goes in exactly one group.
 * The order of the groups, and of the words inside a group, doesn't matter.
 *
 *   [eat, tea, tan, ate, nat, bat]  gives [[eat, tea, ate], [tan, nat], [bat]]
 */
public class GroupAnagrams {

    // Given ___, I need to find ___, so I will ___.
    private static boolean anagrams(String word1, String word2) {

        if (word1.length() != word2.length()) {

            return false;
        }

        int CHARACTER_RANGE = 256;
        int[] count = new int[CHARACTER_RANGE];
        for (int i = 0; i < word1.length(); i++) {
            count[word1.charAt(i)]++;
            count[word2.charAt(i)]--;
        }

        for (int j : count) {
            if (j != 0) {

                return false;
            }
        }

        return true;
    }

    public static List<List<String>> groupAnagrams(List<String> words) {

        List<List<String>> result = new ArrayList<>();
        for (String word : words) {
            if (result.isEmpty()) {
                result.add(new ArrayList<>(Collections.singleton(word)));

                continue;
            }

            boolean added = false;
            for (List<String> groups : result) {
                if (groups.isEmpty()) {

                    continue;
                }

                if (anagrams(groups.get(0), word)) {
                    groups.add(word);
                    added = true;

                    break;
                }
            }

            if (!added) {
                result.add(new ArrayList<>(Collections.singleton(word)));
            }
        }

        return result;
    }
}
