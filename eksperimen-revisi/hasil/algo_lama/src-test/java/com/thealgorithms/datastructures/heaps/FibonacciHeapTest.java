package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class FibonacciHeapTest {
    @Test
    void shouldMatchPriorityQueueAfterManyInsertionsAndDeleteMinOperations() {
        FibonacciHeap heap = new FibonacciHeap();
        PriorityQueue<Integer> model = new PriorityQueue<>();
        for (int value : new int[] {19, 4, 11, 0, 6, 18, 3, 7, 2, 14, 8, 1, 12, 5, 10, 9, 13, 17, 15, 16}) {
            heap.insert(value);
            model.offer(value);
            assertThat(heap.size()).isEqualTo(model.size());
            assertThat(heap.findMin().getKey()).isEqualTo(model.peek());
        }

        while (!model.isEmpty()) {
            assertThat(heap.findMin().getKey()).isEqualTo(model.peek());
            heap.deleteMin();
            model.remove();
            assertThat(heap.size()).isEqualTo(model.size());
            if (!model.isEmpty()) {
                assertThat(heap.findMin().getKey()).isEqualTo(model.peek());
            }
        }
        assertThat(heap.empty()).isTrue();
        assertThat(heap.findMin()).isNull();
        assertThat(heap.countersRep()).isEmpty();
        assertThat(heap.potential()).isZero();
    }

    @Test
    void shouldRetainAndDeleteHandlesForNestedHeapNodes() {
        FibonacciHeap heap = new FibonacciHeap();
        FibonacciHeap.HeapNode target = null;
        for (int value = 40; value >= 1; value--) {
            FibonacciHeap.HeapNode node = heap.insert(value);
            if (value == 23) {
                target = node;
            }
        }

        assertThat(target).isNotNull();
        assertThat(target.getKey()).isEqualTo(23);
        int originalSize = heap.size();
        heap.delete(target);

        assertThat(heap.size()).isEqualTo(originalSize - 1);
        assertThat(heap.findMin().getKey()).isEqualTo(1);
        while (!heap.empty()) {
            assertThat(heap.findMin().getKey()).isNotEqualTo(23);
            heap.deleteMin();
        }
    }

    @Test
    void shouldMeldHeapsAndLeaveEmptyHeapUnchanged() {
        FibonacciHeap first = new FibonacciHeap(8);
        first.insert(2);
        FibonacciHeap second = new FibonacciHeap();
        second.insert(5);
        second.insert(1);

        first.meld(second);

        assertThat(first.size()).isEqualTo(4);
        assertThat(first.findMin().getKey()).isEqualTo(1);
        FibonacciHeap empty = new FibonacciHeap();
        first.meld(empty);
        assertThat(first.size()).isEqualTo(4);
        assertThat(first.findMin().getKey()).isEqualTo(1);
    }

    @Test
    void shouldHandleEmptyAndSingleNodeDeleteMinAndCounters() {
        FibonacciHeap heap = new FibonacciHeap();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.findMin()).isNull();
        assertThat(heap.size()).isZero();
        assertThat(heap.countersRep()).isEmpty();
        heap.deleteMin();

        heap.insert(3);
        assertThat(heap.countersRep()).containsExactly(1);
        assertThat(heap.size()).isEqualTo(1);
        heap.deleteMin();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.size()).isZero();
    }
}
