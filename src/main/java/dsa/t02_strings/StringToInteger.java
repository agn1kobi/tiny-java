package dsa.t02_strings;

/*
 * [medium] Turn text into an int, without Integer.parseInt or similar.
 *
 * Read the text from left to right:
 *   1. Skip spaces at the start.
 *   2. Read one optional + or - sign.
 *   3. Read digits until something is not a digit. Ignore the rest.
 * If there are no digits at that point, return 0.
 * If the number doesn't fit in an int, return Integer.MAX_VALUE or Integer.MIN_VALUE.
 *
 *   "42"            gives 42
 *   "   -7 apples"  gives -7
 *   "apples 7"      gives 0
 */
public class StringToInteger {

    // Given ___, I need to find ___, so I will ___.

    public static int toInteger(String text) {

        if (text == null || text.isBlank()) {

            return 0;
        }

        char[] charsInText = text.trim().toCharArray();
        long result = 0;
        int sign = 1;
        int start = 0;
        if (charsInText[0] == '-') {
            start = 1;
            sign = -1;
        } else if (charsInText[0] == '+') {
            start = 1;
        }

        for (int i = start; i < charsInText.length; i++) {
            char characterUnderTest = charsInText[i];
            if (!(Character.isDigit(characterUnderTest))) {

                return (int) result * sign;
            }

            result = result * 10 + charsInText[i] - '0';
            if (result * sign > Integer.MAX_VALUE) {

                return Integer.MAX_VALUE;
            }

            if (result * sign < Integer.MIN_VALUE) {

                return Integer.MIN_VALUE;
            }
        }

        return (int) result * sign;
    }
}
