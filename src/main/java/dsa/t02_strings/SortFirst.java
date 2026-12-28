package dsa.t02_strings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * After sorting alphabetically, the first and last words are the most different.
 * Whatever they share, every word between them shares too. So compare only those two.
 */
public class SortFirst implements PrefixFinder {

    @Override
    public String longestCommonPrefix(List<String> words) {
        List<String> sorted = new ArrayList<>(words); // List.of(...) can't be sorted, so copy
        Collections.sort(sorted);
        String a = sorted.get(0);
        String b = sorted.get(sorted.size() - 1);

        int j = 0;
        while (j < a.length() && j < b.length() && a.charAt(j) == b.charAt(j)) {
            j++;
        }
        return a.substring(0, j);
    }
}
