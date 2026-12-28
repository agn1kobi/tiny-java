package dsa.t02_strings;

import java.util.List;

/*
 * [easy] What is the longest start that all the words share?
 *
 * There is at least one word. Return "" if they share nothing.
 *
 *   [flower, flow, flight]  gives "fl"
 *   [dog, car]              gives ""
 */
public class LongestCommonPrefix {

    // Given ___, I need to find ___, so I will ___.

    public static String longestCommonPrefix(List<String> words) {


        char[] initWord = words.get(0).toCharArray();
        int until = initWord.length;
        for (String s : words) {
            if (until == 0) {

                return "";
            }

            char[] word = s.toCharArray();
            if (word.length < until) {
                until = word.length;
            }

            for (int j = 0; j < until; j++) {
                if (initWord[j] != word[j]) {
                    until = j;
                }
            }
        }

        return String.valueOf(initWord).substring(0, until);
    }
}
