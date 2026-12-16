package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Test;

class ThreadSafeQueueTest {
    @Test
    void offersAndPollsInFifoOrderAtCapacity() throws InterruptedException {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(2);

        assertThat(queue.capacity()).isEqualTo(2);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.poll()).isNull();
        assertThat(queue.offer(1)).isTrue();
        assertThat(queue.offer(2)).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.offer(3)).isFalse();
        assertThat(queue.poll()).isEqualTo(1);
        queue.enqueue(3);
        assertThat(queue.dequeue()).isEqualTo(2);
        assertThat(queue.dequeue()).isEqualTo(3);
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void rejectsInvalidCapacityAndNullItems() {
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> new ThreadSafeQueue<>(0));
        ThreadSafeQueue<String> queue = new ThreadSafeQueue<>(1);
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> queue.offer(null));

        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> queue.enqueue(null));
        assertThat(queue.size()).isZero();
    }

    @Test
    void interruptedWaitsRestoreTheLockAndPropagateInterruption() throws InterruptedException {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(1);
        Thread.currentThread().interrupt();
        assertThatExceptionOfType(InterruptedException.class).isThrownBy(queue::dequeue);
        assertThat(Thread.interrupted()).isFalse();

        queue.enqueue(1);
        Thread.currentThread().interrupt();
        assertThatExceptionOfType(InterruptedException.class).isThrownBy(() -> queue.enqueue(2));
        assertThat(Thread.interrupted()).isFalse();
        assertThat(queue.poll()).isEqualTo(1);
    }
}
