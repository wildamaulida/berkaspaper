package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class LinkedQueueTest {
    @Test
    void preservesOrderAcrossQueueOperationsAndIteration() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.toString()).isEqualTo("[]");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peekFront()).isEqualTo(10);
        assertThat(queue.peekRear()).isEqualTo(30);
        assertThat(queue.peek(1)).isEqualTo(10);
        assertThat(queue.peek(2)).isEqualTo(20);
        assertThat(queue.peek(3)).isEqualTo(30);
        assertThat(queue.toString()).isEqualTo("[10, 20, 30]");
        assertThat(queue).containsExactly(10, 20, 30);

        assertThat(queue.dequeue()).isEqualTo(10);
        assertThat(queue.dequeue()).isEqualTo(20);
        assertThat(queue.dequeue()).isEqualTo(30);
        assertThat(queue.isEmpty()).isTrue();
        queue.enqueue(40);
        assertThat(queue.peekRear()).isEqualTo(40);
        queue.clear();
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void rejectsNullAndInvalidPositionsAndThrowsWhenEmpty() {
        LinkedQueue<String> queue = new LinkedQueue<>();
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> queue.enqueue(null));
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(queue::dequeue);
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(queue::peekFront);
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(queue::peekRear);
        assertThatExceptionOfType(IndexOutOfBoundsException.class).isThrownBy(() -> queue.peek(0));
        assertThatExceptionOfType(IndexOutOfBoundsException.class).isThrownBy(() -> queue.peek(1));

        Iterator<String> iterator = queue.iterator();
        assertThat(iterator.hasNext()).isFalse();
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(iterator::next);
        queue.enqueue("one");
        assertThatExceptionOfType(IndexOutOfBoundsException.class).isThrownBy(() -> queue.peek(2));
    }
}
