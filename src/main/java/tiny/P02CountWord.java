package tiny;

import java.util.Arrays;
import java.util.Locale;

/*
 * Problem 2. How many times is the word in the text?
 *
 * Same rules as problem 1: whole words, ignore case, single spaces, no punctuation.
 *
 *   "the cat saw the dog", "the"  gives 2
 *   "the cat saw the dog", "bird" gives 0
 */
public class P02CountWord {

    // Given ___, I need to find ___, so I will ___.

    public static int countWord(String text, String word) {

        String[] words = text.toLowerCase(Locale.ROOT).split(" +");
        int result = 0;
        for(String compareWord: words) {
            if(compareWord.toLowerCase(Locale.ROOT).equals(word.toLowerCase(Locale.ROOT))) {
                result++;
            }
        }

        return result;
    }
}
