package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class MaxHeapTest {
    @Test
    void shouldMatchPriorityQueueModelForConstructionAndExtraction() throws EmptyHeapException {
        List<HeapElement> elements = Arrays.asList(new HeapElement(-8), null, new HeapElement(2), new HeapElement(2), new HeapElement(11));
        MaxHeap heap = new MaxHeap(elements);
        PriorityQueue<Integer> model = new PriorityQueue<>((first, second) -> Integer.compare(second, first));
        for (HeapElement element : elements) {
            if (element != null) {
                model.offer((int) element.getKey());
            }
        }

        assertThat(heap.size()).isEqualTo(model.size());
        while (!model.isEmpty()) {
            assertThat(heap.getElement().getKey()).isEqualTo((double) model.remove());
        }
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void shouldPreserveMaxHeapAfterInsertionsAndArbitraryDeletion() throws EmptyHeapException {
        MaxHeap heap = new MaxHeap(new ArrayList<>());
        PriorityQueue<Integer> model = new PriorityQueue<>((first, second) -> Integer.compare(second, first));
        for (int value : new int[] {7, 3, 12, 4, 10, 1, 8}) {
            heap.insertElement(new HeapElement(value));
            model.offer(value);
        }

        int removed = (int) heap.getElement(2).getKey();
        heap.deleteElement(2);
        model.remove(removed);
        while (!model.isEmpty()) {
            assertThat(heap.getElement().getKey()).isEqualTo((double) model.remove());
        }
    }

    @Test
    void shouldReportInvalidIndicesNullInsertionsAndEmptyOperationsExactly() {
        MaxHeap heap = new MaxHeap(List.of(new HeapElement(4)));
        assertThatThrownBy(() -> heap.getElement(0))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Index 0 is out of heap range [1, 1]");
        assertThatThrownBy(() -> heap.deleteElement(2))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Index 2 is out of heap range [1, 1]");
        assertThatThrownBy(() -> heap.insertElement(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Cannot insert null element");

        MaxHeap emptyHeap = new MaxHeap(new ArrayList<>());
        assertThatThrownBy(emptyHeap::getElement)
            .isInstanceOf(EmptyHeapException.class)
            .hasMessage("Cannot extract from an empty heap");
        assertThatThrownBy(() -> emptyHeap.deleteElement(1))
            .isInstanceOf(EmptyHeapException.class)
            .hasMessage("Cannot delete from an empty heap");
    }

    @Test
    void shouldRejectNullConstructorInput() {
        assertThatThrownBy(() -> new MaxHeap(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input list cannot be null");
    }
}
