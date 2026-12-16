package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PriorityQueuesTest {

    @Test
    void removesValuesInDescendingPriorityOrder() {
        PriorityQueue queue = new PriorityQueue(4);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
        assertThatThrownBy(queue::remove).isInstanceOf(RuntimeException.class);

        queue.insert(4);
        assertThat(queue.peek()).isEqualTo(4);
        assertThat(queue.getSize()).isEqualTo(1);
        queue.insert(1);
        assertThat(queue.getSize()).isEqualTo(2);
        queue.insert(7);
        assertThat(queue.peek()).isEqualTo(7);
        assertThat(queue.getSize()).isEqualTo(3);
        queue.insert(3);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.getSize()).isEqualTo(4);
        assertThatThrownBy(() -> queue.insert(9)).isInstanceOf(RuntimeException.class);

        assertThat(queue.remove()).isEqualTo(7);
        assertThat(queue.getSize()).isEqualTo(3);
        assertThat(queue.peek()).isEqualTo(4);
        assertThat(queue.remove()).isEqualTo(4);
        assertThat(queue.getSize()).isEqualTo(2);
        assertThat(queue.remove()).isEqualTo(3);
        assertThat(queue.getSize()).isEqualTo(1);
        assertThat(queue.remove()).isEqualTo(1);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.getSize()).isZero();
    }

    @Test
    void defaultConstructorProvidesElevenUsableSlots() {
        PriorityQueue queue = new PriorityQueue();

        for (int value = 0; value < 11; value++) {
            queue.insert(value);
            assertThat(queue.getSize()).isEqualTo(value + 1);
        }
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.peek()).isEqualTo(10);
        assertThatThrownBy(() -> queue.insert(11)).isInstanceOf(RuntimeException.class);
    }

    @Test
    void equalPrioritiesRemainValidWhenSinking() {
        PriorityQueue queue = new PriorityQueue(3);
        queue.insert(5);
        queue.insert(5);
        queue.insert(5);

        assertThat(queue.remove()).isEqualTo(5);
        assertThat(queue.getSize()).isEqualTo(2);
        assertThat(queue.remove()).isEqualTo(5);
        assertThat(queue.getSize()).isEqualTo(1);
        assertThat(queue.remove()).isEqualTo(5);
        assertThat(queue.isEmpty()).isTrue();
    }
}
