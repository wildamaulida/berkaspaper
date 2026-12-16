package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ThreadSafeQueueTest {

    @Test
    void offersPollsAndWrapsAroundInFifoOrder() throws InterruptedException {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(2);
        assertThat(queue.capacity()).isEqualTo(2);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.size()).isZero();
        assertThat(queue.poll()).isNull();

        queue.enqueue(1);
        assertThat(queue.offer(2)).isTrue();
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.offer(3)).isFalse();
        assertThat(queue.poll()).isEqualTo(1);
        assertThat(queue.size()).isEqualTo(1);
        queue.enqueue(3);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.dequeue()).isEqualTo(2);
        assertThat(queue.dequeue()).isEqualTo(3);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
    }

    @Test
    void validatesCapacityAndRejectsNullItems() {
        assertThatThrownBy(() -> new ThreadSafeQueue<>(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new ThreadSafeQueue<>(-1)).isInstanceOf(IllegalArgumentException.class);

        ThreadSafeQueue<String> queue = new ThreadSafeQueue<>(1);
        assertThatThrownBy(() -> queue.offer(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> queue.enqueue(null)).isInstanceOf(IllegalArgumentException.class);
        assertThat(queue.isEmpty()).isTrue();
    }
}
