package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class LeftistHeapTest {
    @Test
    void shouldExtractInPriorityQueueOrderIncludingDuplicates() {
        LeftistHeap heap = new LeftistHeap();
        PriorityQueue<Integer> model = new PriorityQueue<>();
        for (int value : new int[] {5, -4, 8, 1, -4, Integer.MAX_VALUE, Integer.MIN_VALUE}) {
            heap.insert(value);
            model.offer(value);
        }

        while (!model.isEmpty()) {
            assertThat(heap.extractMin()).isEqualTo(model.remove());
        }
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.extractMin()).isEqualTo(-1);
    }

    @Test
    void shouldMergeHeapsAndEmptyTheDonor() {
        LeftistHeap receiver = new LeftistHeap();
        LeftistHeap donor = new LeftistHeap();
        for (int value : new int[] {7, 1, 6}) {
            receiver.insert(value);
        }
        for (int value : new int[] {3, 0, 9}) {
            donor.insert(value);
        }

        receiver.merge(donor);

        assertThat(donor.isEmpty()).isTrue();
        assertThat(receiver.inOrder()).containsExactlyInAnyOrder(7, 1, 6, 3, 0, 9);
        assertThat(receiver.extractMin()).isZero();
        assertThat(receiver.extractMin()).isEqualTo(1);
        assertThat(receiver.extractMin()).isEqualTo(3);
        assertThat(receiver.extractMin()).isEqualTo(6);
        assertThat(receiver.extractMin()).isEqualTo(7);
        assertThat(receiver.extractMin()).isEqualTo(9);
    }

    @Test
    void shouldHandleClearAndMergingEmptyHeaps() {
        LeftistHeap heap = new LeftistHeap();
        LeftistHeap empty = new LeftistHeap();
        heap.merge(empty);
        assertThat(heap.isEmpty()).isTrue();

        heap.insert(2);
        heap.insert(1);
        heap.clear();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.inOrder()).isEqualTo(new ArrayList<>());
        assertThat(heap.extractMin()).isEqualTo(-1);
    }
}
