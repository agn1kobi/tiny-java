package dsa.t02_strings;

import java.util.List;

/*
 * Use the first word as a ruler. Outer loop: letter position. Inner loop: every word.
 * Stop at the first position where a word runs out or has a different letter.
 */
public class Vertical implements PrefixFinder {

    @Override
    public String longestCommonPrefix(List<String> words) {
        String first = words.get(0);
        for (int j = 0; j < first.length(); j++) {
            char c = first.charAt(j);
            for (String word : words) {
                if (j == word.length() || word.charAt(j) != c) {
                    return first.substring(0, j);
                }
            }
        }
        return first;
    }
}
