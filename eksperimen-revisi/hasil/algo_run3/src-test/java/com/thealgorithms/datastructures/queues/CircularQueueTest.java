package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CircularQueueTest {

    @Test
    void wrapsAroundAndMaintainsExactState() {
        CircularQueue<Integer> queue = new CircularQueue<>(3);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThatThrownBy(queue::deQueue).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::peek).isInstanceOf(IllegalStateException.class);

        queue.enQueue(1);
        assertThat(queue.peek()).isEqualTo(1);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.isFull()).isFalse();
        queue.enQueue(2);
        queue.enQueue(3);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.size()).isEqualTo(3);
        assertThatThrownBy(() -> queue.enQueue(4)).isInstanceOf(IllegalStateException.class);

        assertThat(queue.deQueue()).isEqualTo(1);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.peek()).isEqualTo(2);
        queue.enQueue(4);
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peek()).isEqualTo(2);

        assertThat(queue.deQueue()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.deQueue()).isEqualTo(3);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.deQueue()).isEqualTo(4);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();

        queue.enQueue(5);
        assertThat(queue.peek()).isEqualTo(5);
        assertThat(queue.size()).isEqualTo(1);
    }

    @Test
    void rejectsNonPositiveCapacityAndClearsQueue() {
        assertThatThrownBy(() -> new CircularQueue<>(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new CircularQueue<>(-1)).isInstanceOf(IllegalArgumentException.class);

        CircularQueue<String> queue = new CircularQueue<>(2);
        queue.enQueue("first");
        queue.enQueue("second");
        queue.deleteQueue();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.size()).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void queueCanBeReusedAfterDelete() {
        CircularQueue<Integer> queue = new CircularQueue<>(2);
        queue.enQueue(1);
        queue.deleteQueue();

        queue.enQueue(2);

        assertThat(queue.peek()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(1);
    }
}
