package dsa.t04_stacks;

import java.util.ArrayDeque;

/*
 * [medium] How many days until it gets warmer?
 *
 * For each day, return how many days you have to wait for a higher temperature.
 * If it never gets warmer, use 0 for that day.
 *
 *   [73, 74, 75, 71, 69, 72, 76, 73]  gives [1, 1, 4, 2, 1, 1, 0, 0]
 *
 * When it is green: can you avoid looking at the same days again and again?
 */
public class DailyTemperatures {

    // Given ___, I need to find ___, so I will ___.

    public static int[] daysUntilWarmer(int[] temperatures) {

        int[] answer = new int[temperatures.length];
        ArrayDeque<Integer> tempStack = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!tempStack.isEmpty() && temperatures[tempStack.peek()] < temperatures[i]) {
                answer[tempStack.peek()] = i - tempStack.pop();
            }

            tempStack.push(i);
        }

        return answer;
    }
}
