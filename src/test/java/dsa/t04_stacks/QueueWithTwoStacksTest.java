package dsa.t04_stacks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class QueueWithTwoStacksTest {

    @Test
    void firstInFirstOut() {
        QueueWithTwoStacks queue = new QueueWithTwoStacks();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        assertEquals(1, queue.remove());
        assertEquals(2, queue.remove());
        assertEquals(3, queue.remove());
    }

    @Test
    void peekDoesNotRemove() {
        QueueWithTwoStacks queue = new QueueWithTwoStacks();
        queue.add(7);
        queue.add(8);
        assertEquals(7, queue.peek());
        assertEquals(7, queue.peek());
        assertEquals(7, queue.remove());
    }

    @Test
    void addingAfterRemovingKeepsTheOrder() {
        QueueWithTwoStacks queue = new QueueWithTwoStacks();
        queue.add(1);
        queue.add(2);
        assertEquals(1, queue.remove());
        queue.add(3);
        assertEquals(2, queue.remove());
        assertEquals(3, queue.remove());
    }

    @Test
    void knowsWhenItIsEmpty() {
        QueueWithTwoStacks queue = new QueueWithTwoStacks();
        assertTrue(queue.isEmpty());
        queue.add(1);
        assertFalse(queue.isEmpty());
        queue.remove();
        assertTrue(queue.isEmpty());
    }

    @Test
    void notEmptyWhileNumbersAreWaitingToComeOut() {
        QueueWithTwoStacks queue = new QueueWithTwoStacks();
        queue.add(1);
        queue.add(2);
        queue.remove();
        assertFalse(queue.isEmpty());
    }
}
