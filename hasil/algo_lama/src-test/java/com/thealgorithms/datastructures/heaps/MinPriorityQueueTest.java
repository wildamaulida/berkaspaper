package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class MinPriorityQueueTest {
    @Test
    void shouldMatchPriorityQueueForDuplicateAndNegativeValues() {
        MinPriorityQueue heap = new MinPriorityQueue(8);
        PriorityQueue<Integer> model = new PriorityQueue<>();
        for (int value : new int[] {4, -2, 9, -2, 0, 7, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            heap.insert(value);
            model.offer(value);
        }

        assertThat(heap.isFull()).isTrue();
        while (!model.isEmpty()) {
            assertThat(heap.peek()).isEqualTo(model.peek());
            assertThat(heap.delete()).isEqualTo(model.remove());
        }
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void shouldEnforceCapacityAndRejectEmptyOperationsExactly() {
        MinPriorityQueue heap = new MinPriorityQueue(1);
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.isFull()).isFalse();
        assertThatThrownBy(heap::peek).isInstanceOf(IllegalStateException.class).hasMessage("MinPriorityQueue is empty. Cannot peek.");
        assertThatThrownBy(heap::delete).isInstanceOf(IllegalStateException.class).hasMessage("MinPriorityQueue is empty. Cannot delete.");
        heap.insert(1);
        assertThat(heap.isFull()).isTrue();
        assertThatThrownBy(() -> heap.insert(2))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("MinPriorityQueue is full. Cannot insert new element.");
    }

    @Test
    void shouldPrintHeapContents() {
        MinPriorityQueue heap = new MinPriorityQueue(3);
        heap.insert(3);
        heap.insert(1);
        heap.insert(2);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            heap.print();
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo("1 3 2 " + System.lineSeparator());

    }

    /**
     * heapSort is contractually expected to remove all elements after sorting.
     */
    @Tag("suspected-bug")
    @Test
    void shouldRemoveAllElementsDuringHeapSort() {
        MinPriorityQueue heap = new MinPriorityQueue(3);
        heap.insert(3);
        heap.insert(1);
        heap.insert(2);

        heap.heapSort();

        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void shouldCharacterizeHeapSortRemovalBehavior() {
        MinPriorityQueue heap = new MinPriorityQueue(3);
        heap.insert(3);
        heap.insert(1);
        heap.insert(2);

        heap.heapSort();

        assertThat(heap.isEmpty()).isFalse();
    }

    @Test
    void shouldSupportZeroCapacityAsAnInitiallyFullQueue() {
        MinPriorityQueue heap = new MinPriorityQueue(0);
        assertThat(heap.isFull()).isTrue();
        assertThatThrownBy(() -> heap.insert(1))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("MinPriorityQueue is full. Cannot insert new element.");
    }
}
