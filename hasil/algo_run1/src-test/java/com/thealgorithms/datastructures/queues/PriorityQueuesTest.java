package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Test;

class PriorityQueuesTest {
    @Test
    void removesItemsInDescendingPriorityOrder() {
        PriorityQueue queue = new PriorityQueue(4);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        queue.insert(4);
        queue.insert(12);
        queue.insert(7);
        queue.insert(-1);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.getSize()).isEqualTo(4);
        assertThat(queue.peek()).isEqualTo(12);
        assertThatExceptionOfType(RuntimeException.class).isThrownBy(() -> queue.insert(9));
        assertThat(queue.remove()).isEqualTo(12);
        assertThat(queue.remove()).isEqualTo(7);
        assertThat(queue.remove()).isEqualTo(4);
        assertThat(queue.remove()).isEqualTo(-1);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
        assertThatExceptionOfType(RuntimeException.class).isThrownBy(queue::remove);
    }

    @Test
    void defaultConstructorSupportsItsDocumentedCapacity() {
        PriorityQueue queue = new PriorityQueue();
        for (int value = 0; value < 11; value++) {
            queue.insert(value);
        }

        assertThat(queue.isFull()).isTrue();
        assertThat(queue.getSize()).isEqualTo(11);
        assertThat(queue.remove()).isEqualTo(10);
    }
}
