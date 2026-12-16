package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Comparator;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class PriorityQueuesTest {
    @Test
    void shouldMatchReversePriorityQueueForMaxHeapOperations() {
        com.thealgorithms.datastructures.queues.PriorityQueue heap =
            new com.thealgorithms.datastructures.queues.PriorityQueue(5);
        PriorityQueue<Integer> model = new PriorityQueue<>(Comparator.reverseOrder());

        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.isFull()).isFalse();
        assertThatThrownBy(heap::remove).isInstanceOf(RuntimeException.class).hasMessage("Queue is Empty");
        assertThat(heap.peek()).isZero();

        for (int value : new int[] {-5, 12, 0, 12, Integer.MIN_VALUE}) {
            heap.insert(value);
            model.offer(value);
            assertThat(heap.getSize()).isEqualTo(model.size());
            assertThat(heap.peek()).isEqualTo(model.peek());
        }
        assertThat(heap.isFull()).isTrue();
        assertThatThrownBy(() -> heap.insert(100)).isInstanceOf(RuntimeException.class).hasMessage("Queue is full");
        while (!model.isEmpty()) {
            assertThat(heap.remove()).isEqualTo(model.remove());
            assertThat(heap.getSize()).isEqualTo(model.size());
        }
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void shouldProvideDefaultCapacity() {
        com.thealgorithms.datastructures.queues.PriorityQueue heap =
            new com.thealgorithms.datastructures.queues.PriorityQueue();
        for (int value = 0; value < 11; value++) {
            heap.insert(value);
        }

        assertThat(heap.getSize()).isEqualTo(11);
        assertThat(heap.isFull()).isTrue();
        assertThatThrownBy(() -> heap.insert(11)).isInstanceOf(RuntimeException.class).hasMessage("Queue is full");
    }
}
