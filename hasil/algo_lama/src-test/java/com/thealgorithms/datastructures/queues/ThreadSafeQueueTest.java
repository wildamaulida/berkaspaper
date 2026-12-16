package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

final class ThreadSafeQueueTest {
    @Test
    void shouldMatchArrayDequeForNonblockingOperationsAndCapacity() {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(2);
        Queue<Integer> model = new ArrayDeque<>();

        assertThat(queue.capacity()).isEqualTo(2);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.poll()).isNull();
        assertThat(queue.offer(4)).isTrue();
        model.offer(4);
        assertThat(queue.offer(-1)).isTrue();
        model.offer(-1);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.offer(8)).isFalse();
        assertThat(queue.size()).isEqualTo(model.size());
        assertThat(queue.poll()).isEqualTo(model.remove());
        assertThat(queue.offer(8)).isTrue();
        model.offer(8);
        while (!model.isEmpty()) {
            assertThat(queue.poll()).isEqualTo(model.remove());
        }
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.poll()).isNull();
    }

    @Test
    void shouldReleaseBlockedProducerAfterDequeueWithoutSleeping() throws InterruptedException {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(1);
        queue.offer(1);
        CountDownLatch attemptingEnqueue = new CountDownLatch(1);
        CountDownLatch completedEnqueue = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Thread producer = new Thread(() -> {
            attemptingEnqueue.countDown();
            try {
                queue.enqueue(2);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                failure.set(exception);
            } finally {
                completedEnqueue.countDown();
            }
        });
        producer.start();

        assertThat(attemptingEnqueue.await(2, TimeUnit.SECONDS)).isTrue();
        assertThat(completedEnqueue.await(50, TimeUnit.MILLISECONDS)).isFalse();
        assertThat(queue.dequeue()).isEqualTo(1);
        assertThat(completedEnqueue.await(2, TimeUnit.SECONDS)).isTrue();
        producer.join(2_000);
        assertThat(producer.isAlive()).isFalse();
        assertThat(failure.get()).isNull();
        assertThat(queue.poll()).isEqualTo(2);
    }

    @Test
    void shouldReleaseBlockedConsumerAfterOfferWithoutSleeping() throws InterruptedException {
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(1);
        CountDownLatch attemptingDequeue = new CountDownLatch(1);
        CountDownLatch completedDequeue = new CountDownLatch(1);
        AtomicReference<Integer> result = new AtomicReference<>();
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Thread consumer = new Thread(() -> {
            attemptingDequeue.countDown();
            try {
                result.set(queue.dequeue());
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                failure.set(exception);
            } finally {
                completedDequeue.countDown();
            }
        });
        consumer.start();

        assertThat(attemptingDequeue.await(2, TimeUnit.SECONDS)).isTrue();
        assertThat(completedDequeue.await(50, TimeUnit.MILLISECONDS)).isFalse();
        assertThat(queue.offer(9)).isTrue();
        assertThat(completedDequeue.await(2, TimeUnit.SECONDS)).isTrue();
        consumer.join(2_000);
        assertThat(consumer.isAlive()).isFalse();
        assertThat(failure.get()).isNull();
        assertThat(result.get()).isEqualTo(9);
    }

    @Test
    void shouldRejectInvalidCapacityAndNullItemsExactly() {
        assertThatThrownBy(() -> new ThreadSafeQueue<>(0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Capacity must be greater than zero.");
        ThreadSafeQueue<Integer> queue = new ThreadSafeQueue<>(1);
        assertThatThrownBy(() -> queue.enqueue(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Cannot enqueue null item.");
        assertThatThrownBy(() -> queue.offer(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Cannot enqueue null item.");
    }
}
