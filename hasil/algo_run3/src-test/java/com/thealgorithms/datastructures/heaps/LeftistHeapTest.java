package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class LeftistHeapTest {
    @Test
    void insertsExtractsInPriorityOrderAndReturnsEmptySentinel() {
        LeftistHeap heap = new LeftistHeap();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.extractMin()).isEqualTo(-1);
        int expectedSize = 0;
        for (int value : new int[] {8, 3, 5, 1, 7, 2, 4, 6}) {
            heap.insert(value);
            expectedSize++;
            assertThat(heap.isEmpty()).isFalse();
            assertThat(heap.inOrder()).hasSize(expectedSize);
        }

        List<Integer> removed = new ArrayList<>();
        while (!heap.isEmpty()) {
            removed.add(heap.extractMin());
            assertThat(heap.inOrder()).hasSize(8 - removed.size());
        }
        assertThat(removed).containsExactly(1, 2, 3, 4, 5, 6, 7, 8);
        assertThat(heap.inOrder()).isEmpty();
        assertThat(heap.extractMin()).isEqualTo(-1);
    }

    @Test
    void mergesHeapsAndEmptiesTheDonor() {
        LeftistHeap receiver = new LeftistHeap();
        LeftistHeap donor = new LeftistHeap();
        int receiverSize = 0;
        for (int value : new int[] {9, 1, 5}) {
            receiver.insert(value);
            receiverSize++;
            assertThat(receiver.inOrder()).hasSize(receiverSize);
        }
        int donorSize = 0;
        for (int value : new int[] {8, 2, 4, 6}) {
            donor.insert(value);
            donorSize++;
            assertThat(donor.inOrder()).hasSize(donorSize);
        }

        receiver.merge(donor);

        assertThat(donor.isEmpty()).isTrue();
        assertThat(donor.inOrder()).isEmpty();
        assertThat(receiver.isEmpty()).isFalse();
        assertThat(receiver.inOrder()).hasSize(receiverSize + donorSize);
        List<Integer> removed = new ArrayList<>();
        while (!receiver.isEmpty()) {
            removed.add(receiver.extractMin());
            assertThat(receiver.inOrder()).hasSize(7 - removed.size());
        }
        assertThat(removed).containsExactly(1, 2, 4, 5, 6, 8, 9);

        receiver.insert(3);
        receiver.clear();
        assertThat(receiver.isEmpty()).isTrue();
        assertThat(receiver.inOrder()).isEmpty();
    }
}
