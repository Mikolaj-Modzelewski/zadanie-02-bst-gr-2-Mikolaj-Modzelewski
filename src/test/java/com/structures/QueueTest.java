package com.structures;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class QueueTest {
    private Queue<String> queue;

    @BeforeEach
    void setUp() {
        queue = new Queue<>();
    }

    @Test
    void shouldBeEmptyInitially() {
        assertTrue(queue.isEmpty());
    }

    @Test
    void shouldEnqueueElements() {
        queue.enqueue("First");
        assertFalse(queue.isEmpty());
    }

    @Test
    void shouldDequeueElements() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenDequeuingEmptyQueue() {
        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
    }
}