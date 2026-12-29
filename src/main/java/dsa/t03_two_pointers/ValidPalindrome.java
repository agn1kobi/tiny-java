package dsa.t03_two_pointers;

import java.util.Locale;

/*
 * [easy] Does the text read the same in both directions?
 *
 * Look only at letters and digits, and ignore case. If there are none, the answer is true.
 *
 *   "A man, a plan, a canal: Panama"  gives true
 *   "race a car"                      gives false
 */
public class ValidPalindrome {

    // Given ___, I need to find ___, so I will ___.

    public static boolean isPalindrome(String text) {

        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) {

                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
