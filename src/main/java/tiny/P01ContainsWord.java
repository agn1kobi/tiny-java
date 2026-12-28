package tiny;

import java.util.Arrays;
import java.util.Locale;

/*
 * Problem 1. Is the word in the text?
 *
 * Return true if word appears in text as a whole word, ignoring case.
 * Words in text are separated by single spaces. No punctuation. Nothing is null or empty.
 *
 *   "The cat sat", "cat"       gives true
 *   "The CAT sat", "cat"       gives true
 *   "concatenate this", "cat"  gives false
 */
public class P01ContainsWord {

    // Given ___, I need to find ___, so I will ___.

    public static boolean containsWord(String text, String word) {

        String[] words = text.toLowerCase(Locale.ROOT).split(" +");

        return Arrays.asList(words).contains(word.toLowerCase(Locale.ROOT));
    }
}
