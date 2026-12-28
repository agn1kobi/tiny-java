package dsa.t02_strings;

/*
 * [easy] Is one word a reordering of the other?
 *
 * Both words are lower case. Every letter must be used exactly once.
 *
 *   "listen", "silent"  gives true
 *   "rat", "car"        gives false
 */
public class ValidAnagram {

    // Given ___, I need to find ___, so I will ___.

    public static boolean isAnagram(String first, String second) {

        if (first.length() != second.length()) {

            return false;
        }

        int CHARACTER_RANGE = 256;
        int[] count = new int[CHARACTER_RANGE];
        for (int i = 0; i < first.length(); i++) {
            count[first.charAt(i)]++;
            count[second.charAt(i)]--;
        }

        for (int j : count) {
            if (j != 0) {

                return false;
            }
        }

        return true;
    }
}
