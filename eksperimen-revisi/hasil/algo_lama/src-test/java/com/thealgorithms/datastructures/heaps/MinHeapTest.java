package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import org.junit.jupiter.api.Test;

final class MinHeapTest {
    @Test
    void shouldMatchPriorityQueueModelAfterOperations() throws EmptyHeapException {
        List<HeapElement> elements = new ArrayList<>();
        for (int key = 5; key >= 1; key--) {
            elements.add(new HeapElement(key, Integer.toString(key)));
        }
        MinHeap heap = new MinHeap(new ArrayList<>());
        Queue<HeapElement> model = new PriorityQueue<>(
            (first, second) -> Double.compare(first.getKey(), second.getKey()));

        for (HeapElement element : elements) {
            heap.insertElement(element);
            model.offer(element);
        }

        for (int operation = 0; operation < elements.size(); operation++) {
            assertThat(heap.getElement().getKey()).isEqualTo(model.poll().getKey());
        }
        assertThat(heap).matches(MinHeap::isEmpty);
    }

    @Test
    void shouldHeapifyConstructorInputAndIgnoreNullElements() throws EmptyHeapException {
        HeapElement smallest = new HeapElement(-3, "smallest");
        MinHeap heap = new MinHeap(Arrays.asList(new HeapElement(9), null, smallest, new HeapElement(4)));

        assertThat(heap.size()).isEqualTo(3);
        assertThat(heap.getElement(1)).isSameAs(smallest);
        assertThat(heap.getElement()).isSameAs(smallest);
    }

    @Test
    void shouldDeleteAtAnyPositionAndPreserveHeapOrder() throws EmptyHeapException {
        MinHeap heap = new MinHeap(new ArrayList<>());
        for (int key : new int[] {8, 3, 10, 1, 6, 14, 4}) {
            heap.insertElement(new HeapElement(key));
        }

        heap.deleteElement(2);
        assertThat(heap.size()).isEqualTo(6);
        assertThat(heap.getElement().getKey()).isEqualTo(1);
        assertThat(heap.getElement().getKey()).isEqualTo(4);
        assertThat(heap.getElement().getKey()).isEqualTo(6);
        assertThat(heap.getElement().getKey()).isEqualTo(8);
        assertThat(heap.getElement().getKey()).isEqualTo(10);
        assertThat(heap.getElement().getKey()).isEqualTo(14);
    }

    @Test
    void shouldRejectInvalidIndicesAndNullInsertionsWithExactMessages() {
        MinHeap heap = new MinHeap(List.of(new HeapElement(1)));
        assertThatThrownBy(() -> heap.getElement(0))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Index 0 is out of heap range [1, 1]");
        assertThatThrownBy(() -> heap.deleteElement(2))
            .isInstanceOf(IndexOutOfBoundsException.class)
            .hasMessage("Index 2 is out of heap range [1, 1]");
        assertThatThrownBy(() -> heap.insertElement(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Cannot insert null element");
    }

    @Test
    void shouldThrowEmptyHeapExceptionWithExactMessages() {
        MinHeap heap = new MinHeap(new ArrayList<>());

        assertThatThrownBy(heap::getElement)
            .isInstanceOf(EmptyHeapException.class)
            .hasMessage("Cannot extract from empty heap");
        assertThatThrownBy(() -> heap.deleteElement(1))
            .isInstanceOf(EmptyHeapException.class)
            .hasMessage("Cannot delete from empty heap");
    }

    @Test
    void shouldRejectNullConstructorInput() {
        assertThatThrownBy(() -> new MinHeap(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input list cannot be null");
    }

    @Test
    void shouldReturnElementsInAscendingOrderAcrossMixedOperations() throws EmptyHeapException {
        MinHeap heap = new MinHeap(new ArrayList<>());
        PriorityQueue<Integer> model = new PriorityQueue<>();
        int[] values = {Integer.MAX_VALUE, -1, 0, Integer.MIN_VALUE, -1, 12};
        for (int value : values) {
            heap.insertElement(new HeapElement(value));
            model.offer(value);
        }
        while (!model.isEmpty()) {
            assertThat(heap.getElement().getKey()).isEqualTo((double) model.remove());
        }
        assertThat(heap.isEmpty()).isTrue();
    }
}
