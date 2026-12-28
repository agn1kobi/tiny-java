package dsa.t01_arrays_hashing;

import java.util.*;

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

    public static List<List<String>> groupAnagrams(List<String> words) {

        Map<String, List<String>> anagramGroups = new HashMap<>();
        for (String word : words) {
            char[] sortedKey = word.toCharArray();
            Arrays.sort(sortedKey);
            anagramGroups.computeIfAbsent(Arrays.toString(sortedKey), k -> new ArrayList<>()).add(word);
        }

        return anagramGroups.values().stream().toList();
    }
}
