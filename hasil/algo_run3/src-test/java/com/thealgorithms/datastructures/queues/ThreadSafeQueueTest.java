package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ThreadSafeQueueTest {

    @Test
    void offersPollsAndWrapsAroundAtCapacity() {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(2);

        assertThat(queue.capacity()).isEqualTo(2);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue.poll()).isNull();
        assertThat(queue.offer(1)).isTrue();
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.offer(2)).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.offer(3)).isFalse();

        assertThat(queue.poll()).isEqualTo(1);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.offer(3)).isTrue();
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.poll()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.poll()).isEqualTo(3);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue.poll()).isNull();
    }

    @Test
    void blockingOperationsCompleteWhenSpaceAndItemsAreAvailable() throws InterruptedException {
        ThreadSafeQueue<String> queue = new ThreadSafeQueue<>(1);

        queue.enqueue("first");
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.dequeue()).isEqualTo("first");
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
        queue.enqueue("second");
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.dequeue()).isEqualTo("second");
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void blockedOperationsRespondToInterruptWithoutWaiting() throws InterruptedException {
        ThreadSafeQueue<Integer> fullQueue = new ThreadSafeQueue<>(1);
        fullQueue.offer(1);
        Thread.currentThread().interrupt();
        assertThatThrownBy(() -> fullQueue.enqueue(2)).isInstanceOf(InterruptedException.class);
        assertThat(Thread.interrupted()).isFalse();
        assertThat(fullQueue.size()).isEqualTo(1);
        assertThat(fullQueue.poll()).isEqualTo(1);

        ThreadSafeQueue<Integer> emptyQueue = new ThreadSafeQueue<>(1);
        Thread.currentThread().interrupt();
        assertThatThrownBy(emptyQueue::dequeue).isInstanceOf(InterruptedException.class);
        assertThat(Thread.interrupted()).isFalse();
        assertThat(emptyQueue.isEmpty()).isTrue();
    }

    @Test
    void rejectsInvalidCapacityAndNullItems() {
        assertThatThrownBy(() -> new ThreadSafeQueue<>(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new ThreadSafeQueue<>(-1)).isInstanceOf(IllegalArgumentException.class);

        ThreadSafeQueue<String> queue = new ThreadSafeQueue<>(1);
        assertThatThrownBy(() -> queue.enqueue(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> queue.offer(null)).isInstanceOf(IllegalArgumentException.class);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
    }
}
