package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class PriorityQueuesTest {

    @Test
    void removesValuesInDescendingPriorityOrder() {
        PriorityQueue queue = new PriorityQueue(5);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
        assertThatThrownBy(queue::remove).isInstanceOf(RuntimeException.class);

        queue.insert(4);
        queue.insert(12);
        queue.insert(-3);
        queue.insert(12);
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.getSize()).isEqualTo(4);
        assertThat(queue.peek()).isEqualTo(12);
        assertThat(queue.remove()).isEqualTo(12);
        assertThat(queue.remove()).isEqualTo(12);
        assertThat(queue.remove()).isEqualTo(4);
        assertThat(queue.remove()).isEqualTo(-3);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
    }

    @Test
    void enforcesCapacityForConfiguredAndDefaultQueues() {
        PriorityQueue smallQueue = new PriorityQueue(1);
        smallQueue.insert(7);
        assertThat(smallQueue.isFull()).isTrue();
        assertThatThrownBy(() -> smallQueue.insert(8)).isInstanceOf(RuntimeException.class);
        assertThat(smallQueue.remove()).isEqualTo(7);
        assertThat(smallQueue.isFull()).isFalse();

        PriorityQueue defaultQueue = new PriorityQueue();
        for (int value = 0; value < 11; value++) {
            defaultQueue.insert(value);
        }
        assertThat(defaultQueue.isFull()).isTrue();
        assertThat(defaultQueue.getSize()).isEqualTo(11);
        assertThatThrownBy(() -> defaultQueue.insert(11)).isInstanceOf(RuntimeException.class);
    }
}
