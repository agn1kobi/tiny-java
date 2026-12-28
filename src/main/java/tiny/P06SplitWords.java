package tiny;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/*
 * Problem 6. Split messy text into clean words.
 *
 * Words are separated by spaces, commas and full stops, and there can be several in a row.
 * Return the words in lower case, in order. Never return an empty string as a word.
 * Text can be empty, but it is never null.
 *
 *   "Hello, World."     gives [hello, world]
 *   "  one,,two... "    gives [one, two]
 *   ""                  gives []
 */
public class P06SplitWords {

    // Given ___, I need to find ___, so I will ___.

    public static List<String> splitWords(String text) {

        if(text == null || text.isBlank()) {

            return List.of();
        }

        return Arrays.stream(text.toLowerCase(Locale.ROOT).split("[ .,]+")).toList().stream().filter(s -> !s.isBlank()).toList();
    }
}
