package dsa.t04_stacks;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/*
 * [easy] Build a queue using only two stacks.
 *
 * The first number added is the first one out.
 * Store the numbers in two stacks, and only use push, pop, peek and isEmpty on them.
 * The tests never call remove or peek on an empty queue.
 *
 *   add 1, add 2, remove gives 1, peek gives 2
 */
public class QueueWithTwoStacks {

    // Given ___, I need to keep track of ___, so I will store ___.
    private final Deque<Integer> inStack;
    private final Deque<Integer> outStack;

    public QueueWithTwoStacks() {
        inStack = new ArrayDeque<>();
        outStack = new ArrayDeque<>();
    }

    public void add(int number) {
        inStack.push(number);
    }

    public int remove() {

        if (!outStack.isEmpty()) {

            return outStack.pop();
        }

        while (!inStack.isEmpty()) {
            outStack.push(inStack.pop());
        }

        if (outStack.isEmpty()) {

            throw new NoSuchElementException("trash");
        }

        return outStack.pop();

    }

    public int peek() {

        if (!outStack.isEmpty()) {

            return outStack.peek();
        }

        while (!inStack.isEmpty()) {
            outStack.push(inStack.pop());
        }

        if (outStack.isEmpty()) {

            throw new NoSuchElementException("trash");
        }

        return outStack.peek();
    }

    public boolean isEmpty() {

        return (inStack.isEmpty() && outStack.isEmpty());
    }
}
