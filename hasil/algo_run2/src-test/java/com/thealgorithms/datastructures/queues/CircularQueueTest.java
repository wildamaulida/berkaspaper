package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CircularQueueTest {

    @Test
    void wrapsAroundAndPreservesFifoOrderAndState() {
        CircularQueue<Integer> queue = new CircularQueue<>(3);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.size()).isZero();
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peek()).isEqualTo(1);
        assertThatThrownBy(() -> queue.enQueue(4)).isInstanceOf(IllegalStateException.class);

        assertThat(queue.deQueue()).isEqualTo(1);
        queue.enQueue(4);
        assertThat(queue.peek()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.deQueue()).isEqualTo(2);
        assertThat(queue.deQueue()).isEqualTo(3);
        assertThat(queue.deQueue()).isEqualTo(4);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.size()).isZero();
    }

    @Test
    void rejectsInvalidCapacityAndEmptyReads() {
        assertThatThrownBy(() -> new CircularQueue<>(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CircularQueue<>(-1)).isInstanceOf(IllegalArgumentException.class);

        CircularQueue<Integer> queue = new CircularQueue<>(1);
        assertThatThrownBy(queue::deQueue).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::peek).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void deleteQueueClearsQueueState() {
        CircularQueue<Integer> queue = new CircularQueue<>(2);
        queue.enQueue(8);
        queue.enQueue(9);

        queue.deleteQueue();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.size()).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void deleteQueueLeavesQueueReusable() {
        CircularQueue<Integer> queue = new CircularQueue<>(2);
        queue.enQueue(1);
        queue.deleteQueue();

        queue.enQueue(2);

        assertThat(queue.peek()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(1);
    }
}
