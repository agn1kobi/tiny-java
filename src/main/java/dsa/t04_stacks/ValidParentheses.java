package dsa.t04_stacks;

import java.util.ArrayDeque;

/*
 * [easy] Are all the brackets closed in the right order?
 *
 * The text contains only ( ) [ ] { and }. Empty text is valid.
 *
 *   "([])"  gives true
 *   "([)]"  gives false
 */
public class ValidParentheses {

    // Given ___, I need to find ___, so I will ___.

    public static boolean isValid(String text) {

        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {

            char charInText = text.charAt(i);
            if (charInText == '[' || charInText == '(' || charInText == '{') {
                stack.push(charInText == '[' ? ']' : charInText == '(' ? ')' : '}');
            } else if (stack.peek() != null && stack.peek() == charInText) {
                stack.pop();
            } else {

                return false;
            }
        }

        return stack.isEmpty();
    }
}
