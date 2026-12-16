package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

final class LinkedQueueTest {
    @Test
    void shouldMatchLinkedListForEnqueueIndexedPeekIterationAndDequeue() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        LinkedList<Integer> model = new LinkedList<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.toString()).isEqualTo("[]");
        assertThatThrownBy(queue::dequeue).isInstanceOf(NoSuchElementException.class).hasMessage("Queue is empty");
        assertThatThrownBy(queue::peekFront).isInstanceOf(NoSuchElementException.class).hasMessage("Queue is empty");
        assertThatThrownBy(queue::peekRear).isInstanceOf(NoSuchElementException.class).hasMessage("Queue is empty");

        for (int value : new int[] {6, -2, 9, 6}) {
            queue.enqueue(value);
            model.add(value);
        }
        assertThat(queue.size()).isEqualTo(model.size());
        assertThat(queue.peekFront()).isEqualTo(model.getFirst());
        assertThat(queue.peekRear()).isEqualTo(model.getLast());
        for (int index = 1; index <= model.size(); index++) {
            assertThat(queue.peek(index)).isEqualTo(model.get(index - 1));
        }
        assertThat(queue).containsExactlyElementsOf(model);
        assertThat(queue.toString()).isEqualTo(model.toString());
        assertThatThrownBy(() -> queue.peek(0))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Position 0 out of range!");
        assertThatThrownBy(() -> queue.peek(5))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Position 5 out of range!");

        Iterator<Integer> iterator = queue.iterator();
        assertThat(queue.dequeue()).isEqualTo(model.removeFirst());
        assertThat(iterator.next()).isEqualTo(6);
        assertThat(queue).containsExactlyElementsOf(model);
        queue.clear();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThatThrownBy(() -> queue.peek(1))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Position 1 out of range!");
    }

    @Test
    void shouldRejectNullEnqueueAndExhaustedIterator() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        assertThatThrownBy(() -> queue.enqueue(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Cannot enqueue null data");
        Iterator<Integer> iterator = queue.iterator();
        assertThatThrownBy(iterator::next).isInstanceOf(NoSuchElementException.class);
    }
}
