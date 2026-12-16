package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FibonacciHeapTest {
    @Test
    void insertsReportsMinimumSizeAndDeletesMinimums() {
        FibonacciHeap heap = new FibonacciHeap();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.findMin()).isNull();
        assertThat(heap.size()).isZero();
        assertThat(heap.countersRep()).isEmpty();
        assertThat(heap.potential()).isZero();
        heap.deleteMin();

        FibonacciHeap.HeapNode eight = heap.insert(8);
        heap.insert(3);
        heap.insert(6);
        assertThat(heap.empty()).isFalse();
        assertThat(heap.size()).isEqualTo(3);
        assertThat(heap.findMin().getKey()).isEqualTo(3);
        assertThat(heap.potential()).isEqualTo(3);
        assertThat(heap.countersRep()).isNotEmpty();
        heap.delete(eight);
        assertThat(heap.size()).isEqualTo(2);
        assertThat(heap.findMin().getKey()).isEqualTo(3);
        heap.deleteMin();
        assertThat(heap.findMin().getKey()).isEqualTo(6);
        heap.deleteMin();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.size()).isZero();
    }

    @Test
    void meldsHeapsAndRetainsBothSetsOfNodes() {
        FibonacciHeap first = new FibonacciHeap();
        FibonacciHeap second = new FibonacciHeap(5);
        first.insert(9);
        first.insert(2);
        first.meld(second);

        assertThat(first.size()).isEqualTo(3);
        assertThat(first.findMin().getKey()).isEqualTo(2);
        first.deleteMin();
        assertThat(first.findMin().getKey()).isEqualTo(5);
        first.deleteMin();
        assertThat(first.findMin().getKey()).isEqualTo(9);
        first.deleteMin();
        assertThat(first.empty()).isTrue();

        first.meld(new FibonacciHeap());
        assertThat(first.size()).isZero();
    }

    @Test
    void consolidatesRootsAfterRepeatedDeleteMinOperations() {
        FibonacciHeap heap = new FibonacciHeap();
        for (int value = 12; value >= 1; value--) {
            heap.insert(value);
        }

        for (int expected = 1; expected <= 12; expected++) {
            assertThat(heap.findMin().getKey()).isEqualTo(expected);
            heap.deleteMin();
            assertThat(heap.size()).isEqualTo(12 - expected);
        }
        assertThat(heap.empty()).isTrue();
        assertThat(FibonacciHeap.totalLinks()).isPositive();
    }

    @Test
    void deletingSiblingNodesExercisesMarkedAncestorCascadingCuts() {
        FibonacciHeap heap = new FibonacciHeap();
        FibonacciHeap.HeapNode[] nodes = new FibonacciHeap.HeapNode[16];
        for (int value = 15; value >= 0; value--) {
            nodes[value] = heap.insert(value);
        }
        heap.deleteMin();
        int cutsBefore = FibonacciHeap.totalCuts();

        heap.delete(nodes[13]);
        assertThat(heap.size()).isEqualTo(14);
        heap.delete(nodes[14]);

        assertThat(heap.size()).isEqualTo(13);
        assertThat(heap.findMin().getKey()).isEqualTo(1);
        assertThat(FibonacciHeap.totalCuts() - cutsBefore).isEqualTo(3);
    }
}
