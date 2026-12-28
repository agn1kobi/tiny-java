package tiny;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
 * Problem 9. Find the pages that contain ALL the words.
 *
 * pages maps a url to the text on that page. Return the urls of the pages whose text
 * contains every word in the query. Whole words only, ignore case, any order.
 * Text and query can both contain spaces, commas and full stops.
 * If the query has no words in it, return an empty set.
 *
 *   /pets has "A cat, a dog and a bird."
 *   /dogs has "My DOG sat"
 *
 *   query "dog"      gives {/pets, /dogs}
 *   query "dog cat"  gives {/pets}
 *
 * You can call your own methods from earlier problems, such as P06SplitWords.splitWords(...).
 */
public class P09SearchPages {

    // Given ___, I need to find ___, so I will ___.

    public static Set<String> searchPages(Map<String, String> pages, String query) {

        Set<String> results = new HashSet<>();
        for (var page : pages.entrySet()) {
            String text = page.getValue();
            String url = page.getKey();
            Set<String> tokenizedText = new HashSet<>(P06SplitWords.splitWords(text));
            Set<String> tokenizedQuery = new HashSet<>(P06SplitWords.splitWords(query));
            if (tokenizedQuery.isEmpty()) {

                break;
            }

            if (tokenizedText.containsAll(tokenizedQuery)) {
                results.add(url);
            }
        }

        return results;
    }
}
