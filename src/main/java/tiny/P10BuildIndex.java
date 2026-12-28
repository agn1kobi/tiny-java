package tiny;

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
        throw new UnsupportedOperationException("Not solved yet");
    }
}
