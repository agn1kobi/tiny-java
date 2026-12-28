package tiny;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
 * Problem 10. Build a search index: word to pages.
 *
 * pages maps a url to the text on that page. Return a map from each word, in lower case,
 * to the set of urls whose text contains it.
 * Text can contain spaces, commas and full stops. pages can be empty.
 *
 *   /a has "Red car"
 *   /b has "red, red bike."
 *
 *   gives {red=[/a, /b], car=[/a], bike=[/b]}
 */
public class P10BuildIndex {

    // Given ___, I need to find ___, so I will ___.

    public static Map<String, Set<String>> buildIndex(Map<String, String> pages) {

        Map<String, Set<String>> index = new HashMap<>();
        for (var page : pages.entrySet()) {
            String text = page.getValue();
            String url = page.getKey();
            Set<String> tokenizedText = new HashSet<>(P06SplitWords.splitWords(text));
            for (String token : tokenizedText) {
                if (token.isBlank()) {

                    break;
                }

                index.computeIfAbsent(token, k -> new HashSet<>()).add(url);
            }
        }

        return index;
    }
}
