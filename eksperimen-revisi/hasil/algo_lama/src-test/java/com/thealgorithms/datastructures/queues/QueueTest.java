package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.Queue;
import org.junit.jupiter.api.Test;

final class QueueTest {
    @Test
    void shouldMatchArrayDequeAcrossWraparoundAndRejectOverflow() {
        com.thealgorithms.datastructures.queues.Queue<Integer> queue = new com.thealgorithms.datastructures.queues.Queue<>(3);
        Queue<Integer> model = new ArrayDeque<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.toString()).isEqualTo("[]");
        assertThatThrownBy(queue::remove)
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Queue is empty, cannot remove element");
        assertThatThrownBy(queue::peekFront)
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Queue is empty, cannot peek front");
        assertThatThrownBy(queue::peekRear)
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Queue is empty, cannot peek rear");

        for (int value : new int[] {3, -1, 8}) {
            assertThat(queue.insert(value)).isTrue();
            model.offer(value);
        }
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.insert(4)).isFalse();
        assertThat(queue.peekFront()).isEqualTo(model.peek());
        assertThat(queue.peekRear()).isEqualTo(8);
        assertThat(queue.getSize()).isEqualTo(model.size());
        assertThat(queue.toString()).isEqualTo("[3, -1, 8]");

        assertThat(queue.remove()).isEqualTo(model.remove());
        assertThat(queue.insert(4)).isTrue();
        model.offer(4);
        while (!model.isEmpty()) {
            assertThat(queue.remove()).isEqualTo(model.remove());
        }
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
    }

    @Test
    void shouldRejectNonPositiveCapacityExactly() {
        assertThatThrownBy(() -> new com.thealgorithms.datastructures.queues.Queue<>(0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Queue capacity must be greater than 0");
    }
}
