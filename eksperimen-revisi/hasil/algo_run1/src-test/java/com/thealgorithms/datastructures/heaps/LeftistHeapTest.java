package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LeftistHeapTest {
    @Test
    void insertsAndExtractsMinimumsAndReturnsInOrderContents() {
        LeftistHeap heap = new LeftistHeap();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.extractMin()).isEqualTo(-1);
        heap.insert(8);
        heap.insert(3);
        heap.insert(7);
        heap.insert(-2);
        assertThat(heap.isEmpty()).isFalse();
        assertThat(heap.inOrder()).containsExactly(8, 3, 7, -2);
        assertThat(heap.extractMin()).isEqualTo(-2);
        assertThat(heap.extractMin()).isEqualTo(3);
        assertThat(heap.extractMin()).isEqualTo(7);
        assertThat(heap.extractMin()).isEqualTo(8);
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void mergesHeapsAndEmptiesTheDonor() {
        LeftistHeap first = new LeftistHeap();
        LeftistHeap second = new LeftistHeap();
        first.insert(4);
        first.insert(9);
        second.insert(1);
        second.insert(6);

        first.merge(second);

        assertThat(second.isEmpty()).isTrue();
        assertThat(first.inOrder()).containsExactly(6, 1, 9, 4);
        assertThat(first.extractMin()).isEqualTo(1);
        assertThat(first.extractMin()).isEqualTo(4);
    }

    @Test
    void clearResetsHeapAndMergingEmptyHeapIsSafe() {
        LeftistHeap heap = new LeftistHeap();
        LeftistHeap empty = new LeftistHeap();
        heap.insert(5);
        heap.merge(empty);
        assertThat(heap.extractMin()).isEqualTo(5);
        heap.insert(2);
        heap.clear();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.inOrder()).isEmpty();
        heap.merge(empty);
        assertThat(heap.isEmpty()).isTrue();
    }
}
