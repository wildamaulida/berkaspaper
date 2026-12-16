package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class FibonacciHeapTest {
    @Test
    void emptyAndSingleNodeOperationsMaintainState() {
        FibonacciHeap heap = new FibonacciHeap();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThat(heap.findMin()).isNull();
        assertThat(heap.countersRep()).isEmpty();
        assertThat(heap.potential()).isZero();

        heap.deleteMin();
        assertThat(heap.empty()).isTrue();

        FibonacciHeap.HeapNode only = heap.insert(8);
        assertThat(heap.findMin()).isSameAs(only);
        assertThat(heap.findMin().getKey()).isEqualTo(8);
        assertThat(heap.size()).isEqualTo(1);
        assertThat(heap.countersRep()).containsExactly(1);
        heap.deleteMin();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThat(heap.potential()).isZero();
    }

    @Test
    void consolidatesRootsAndExtractsEveryKeyInOrder() {
        FibonacciHeap heap = new FibonacciHeap(12);
        int expectedSize = 1;
        for (int key : new int[] {7, 3, 10, 1, 8, 2, 6, 4, 9, 5, 11}) {
            heap.insert(key);
            expectedSize++;
            assertThat(heap.size()).isEqualTo(expectedSize);
        }
        assertThat(heap.size()).isEqualTo(12);
        assertThat(heap.findMin().getKey()).isEqualTo(1);
        assertThat(heap.potential()).isEqualTo(heap.countersRep().length == 0 ? 0 : sum(heap.countersRep()));

        List<Integer> removed = new ArrayList<>();
        while (!heap.empty()) {
            removed.add(heap.findMin().getKey());
            heap.deleteMin();
            assertThat(heap.size()).isEqualTo(12 - removed.size());
        }
        assertThat(removed).containsExactly(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        assertThat(heap.countersRep()).isEmpty();
    }

    @Test
    void meldAndDeleteHandlePreserveTheRemainingMinimums() {
        FibonacciHeap first = new FibonacciHeap();
        FibonacciHeap.HeapNode removable = first.insert(20);
        assertThat(first.size()).isEqualTo(1);
        first.insert(4);
        assertThat(first.size()).isEqualTo(2);
        first.insert(16);
        assertThat(first.size()).isEqualTo(3);
        FibonacciHeap second = new FibonacciHeap(3);
        second.insert(11);
        assertThat(second.size()).isEqualTo(2);
        second.insert(7);
        assertThat(second.size()).isEqualTo(3);

        first.meld(new FibonacciHeap());
        assertThat(first.size()).isEqualTo(3);
        first.meld(second);
        assertThat(first.size()).isEqualTo(6);
        assertThat(first.findMin().getKey()).isEqualTo(3);
        first.delete(removable);
        assertThat(first.size()).isEqualTo(5);

        List<Integer> removed = new ArrayList<>();
        while (!first.empty()) {
            removed.add(first.findMin().getKey());
            first.deleteMin();
        }
        assertThat(removed).containsExactly(3, 4, 7, 11, 16);
    }

    private static int sum(int[] values) {
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }
}
