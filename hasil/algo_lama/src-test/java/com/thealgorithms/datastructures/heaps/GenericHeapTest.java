package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Comparator;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class GenericHeapTest {
    @Test
    void shouldMatchMaxPriorityQueueModelForDuplicatesAndBoundaries() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        PriorityQueue<Integer> model = new PriorityQueue<>(Comparator.reverseOrder());
        for (int value : new int[] {0, -4, 9, 9, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            heap.add(value);
            model.offer(value);
        }

        assertThat(heap.size()).isEqualTo(model.size());
        while (!model.isEmpty()) {
            assertThat(heap.get()).isEqualTo(model.peek());
            assertThat(heap.remove()).isEqualTo(model.remove());
        }
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void shouldRejectNullAndEmptyOperationsWithExactMessages() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        assertThatThrownBy(() -> heap.add(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Cannot insert null into the heap.");
        assertThatThrownBy(heap::get).isInstanceOf(IllegalStateException.class).hasMessage("Heap is empty");
        assertThatThrownBy(heap::remove).isInstanceOf(IllegalStateException.class).hasMessage("Heap is empty");
    }

    @Test
    void shouldRestoreTheHeapAfterIncreasingPriority() {
        GenericHeap<MutablePriority> heap = new GenericHeap<>();
        MutablePriority low = new MutablePriority("low", 1);
        MutablePriority high = new MutablePriority("high", 5);
        MutablePriority middle = new MutablePriority("middle", 3);
        heap.add(low);
        heap.add(high);
        heap.add(middle);

        middle.priority = 10;
        heap.updatePriority(middle);

        assertThat(heap.get()).isSameAs(middle);
        assertThat(heap.remove()).isSameAs(middle);
        assertThat(heap.remove()).isSameAs(high);
        assertThat(heap.remove()).isSameAs(low);
    }

    @Test
    void shouldRejectUpdatingAnElementNotInTheHeap() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        assertThatThrownBy(() -> heap.updatePriority(1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Item not found in the heap");
    }

    private static final class MutablePriority implements Comparable<MutablePriority> {
        private final String name;
        private int priority;

        private MutablePriority(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        @Override
        public int compareTo(MutablePriority other) {
            return Integer.compare(priority, other.priority);
        }

        @Override
        public String toString() {
            return name;
        }
    }
}
