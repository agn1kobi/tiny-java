package dsa.t02_strings;

import java.util.List;

/*
 * Start with the first word as the prefix. For each word, while it doesn't start with
 * the prefix, chop one letter off the end. Always ends: "" is a prefix of every word.
 */
public class StartsWithShrinking implements PrefixFinder {

    @Override
    public String longestCommonPrefix(List<String> words) {
        String prefix = words.get(0);
        for (String word : words) {
            while (!word.startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
