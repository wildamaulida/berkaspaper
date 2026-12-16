package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class LeftistHeapTest {

    @Test
    void insertsAndExtractsValuesInSortedOrderIncludingDuplicates() {
        LeftistHeap heap = new LeftistHeap();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.inOrder()).isEmpty();
        assertThat(heap.extractMin()).isEqualTo(-1);

        List<Integer> expected = new ArrayList<>(List.of(8, 3, 5, 3, -4, 10, 1));
        for (int value : expected) {
            heap.insert(value);
            assertThat(heap.isEmpty()).isFalse();
        }
        assertThat(heap.inOrder()).containsExactlyInAnyOrderElementsOf(expected);
        Collections.sort(expected);
        int remaining = expected.size();
        for (int value : expected) {
            assertThat(heap.extractMin()).isEqualTo(value);
            assertThat(heap.inOrder().size()).isEqualTo(--remaining);
        }
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.inOrder()).isEmpty();
        assertThat(heap.extractMin()).isEqualTo(-1);
    }

    @Test
    void mergesHeapsAndEmptiesTheDonor() {
        LeftistHeap receiver = new LeftistHeap();
        LeftistHeap donor = new LeftistHeap();
        for (int value : List.of(7, 2, 6, 2)) {
            receiver.insert(value);
        }
        for (int value : List.of(9, -1, 4)) {
            donor.insert(value);
        }

        receiver.merge(donor);

        assertThat(donor.isEmpty()).isTrue();
        assertThat(donor.inOrder()).isEmpty();
        List<Integer> expected = new ArrayList<>(List.of(7, 2, 6, 2, 9, -1, 4));
        Collections.sort(expected);
        for (int value : expected) {
            assertThat(receiver.extractMin()).isEqualTo(value);
        }
        assertThat(receiver.isEmpty()).isTrue();

        LeftistHeap empty = new LeftistHeap();
        empty.insert(3);
        empty.merge(new LeftistHeap());
        assertThat(empty.extractMin()).isEqualTo(3);

        LeftistHeap source = new LeftistHeap();
        source.insert(-2);
        empty.merge(source);
        assertThat(source.isEmpty()).isTrue();
        assertThat(empty.extractMin()).isEqualTo(-2);
    }

    @Test
    void clearResetsAllElements() {
        LeftistHeap heap = new LeftistHeap();
        heap.insert(1);
        heap.insert(2);
        heap.clear();

        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.inOrder()).isEmpty();
        assertThat(heap.extractMin()).isEqualTo(-1);
    }

}
