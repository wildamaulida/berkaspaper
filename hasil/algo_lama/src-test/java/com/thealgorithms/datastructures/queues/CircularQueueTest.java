package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.Queue;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class CircularQueueTest {
    @Test
    void shouldMatchArrayDequeAcrossWraparoundAndCapacityBoundaries() {
        CircularQueue<Integer> queue = new CircularQueue<>(3);
        Queue<Integer> model = new ArrayDeque<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThatThrownBy(queue::peek).isInstanceOf(IllegalStateException.class).hasMessage("Queue is empty");
        assertThatThrownBy(queue::deQueue).isInstanceOf(IllegalStateException.class).hasMessage("Queue is empty");

        for (int value : new int[] {4, -2, 9}) {
            queue.enQueue(value);
            model.offer(value);
            assertThat(queue.isFull()).isEqualTo(model.size() == 3);
            assertThat(queue.size()).isEqualTo(model.size());
            assertThat(queue.peek()).isEqualTo(model.peek());
        }
        assertThatThrownBy(() -> queue.enQueue(7)).isInstanceOf(IllegalStateException.class).hasMessage("Queue is full");

        assertThat(queue.deQueue()).isEqualTo(model.remove());
        queue.enQueue(7);
        model.offer(7);
        assertThat(queue.deQueue()).isEqualTo(model.remove());
        assertThat(queue.deQueue()).isEqualTo(model.remove());
        assertThat(queue.deQueue()).isEqualTo(model.remove());
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
    }

    @Test
    void shouldCharacterizeDeletionAndExpectedReuseContract() {
        CircularQueue<Integer> queue = new CircularQueue<>(2);
        queue.enQueue(1);
        queue.deleteQueue();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThatThrownBy(() -> queue.enQueue(2)).isInstanceOf(NullPointerException.class);
    }

    @Tag("suspected-bug")
    @Test
    void shouldAllowEnqueueAfterDeletingQueue() {
        CircularQueue<Integer> queue = new CircularQueue<>(2);
        queue.enQueue(1);
        queue.deleteQueue();

        queue.enQueue(2);

        assertThat(queue.peek()).isEqualTo(2);
    }

    @Test
    void shouldRejectInvalidCapacityExactly() {
        assertThatThrownBy(() -> new CircularQueue<>(0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Size must be greater than 0");
    }
}
