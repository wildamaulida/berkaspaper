package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class MinHeapTest {
    @Test
    void heapifiesInsertsAndExtractsMinimumsWithAccurateSize() throws EmptyHeapException {
        MinHeap heap = new MinHeap(List.of(new HeapElement(4), new HeapElement(9), new HeapElement(1), new HeapElement(7), new HeapElement(3)));
        assertThat(heap.size()).isEqualTo(5);
        assertThat(heap.isEmpty()).isFalse();
        assertThat(heap.getElement(1).getKey()).isEqualTo(1);
        heap.insertElement(new HeapElement(-2));
        assertThat(heap.size()).isEqualTo(6);
        assertThat(heap.getElement().getKey()).isEqualTo(-2);
        assertThat(heap.size()).isEqualTo(5);
        assertThat(heap.getElement().getKey()).isEqualTo(1);
        assertThat(heap.size()).isEqualTo(4);

        heap.deleteElement(2);
        assertThat(heap.size()).isEqualTo(3);
        assertThat(heap.getElement().getKey()).isEqualTo(3);
        assertThat(heap.size()).isEqualTo(2);
        assertThat(heap.getElement().getKey()).isEqualTo(4);
        assertThat(heap.size()).isEqualTo(1);
        assertThat(heap.getElement().getKey()).isEqualTo(9);
        assertThat(heap.size()).isZero();
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void handlesEmptyAndSingletonHeapsAndRejectsInvalidInputs() throws EmptyHeapException {
        MinHeap empty = new MinHeap(List.of());
        assertThat(empty.isEmpty()).isTrue();
        assertThat(empty.size()).isZero();
        assertThatThrownBy(empty::getElement).isInstanceOf(EmptyHeapException.class);
        assertThatThrownBy(() -> empty.deleteElement(1)).isInstanceOf(EmptyHeapException.class);
        assertThatThrownBy(() -> new MinHeap(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> empty.insertElement(null)).isInstanceOf(IllegalArgumentException.class);

        MinHeap heap = new MinHeap(Arrays.asList(new HeapElement(5), null, new HeapElement(2)));
        assertThat(heap.size()).isEqualTo(2);
        assertThat(heap.getElement()).isNotNull();
        assertThat(heap.size()).isEqualTo(1);
        assertThatThrownBy(() -> heap.getElement(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> heap.getElement(2)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> heap.deleteElement(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> heap.deleteElement(2)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThat(heap.size()).isEqualTo(1);
        heap.deleteElement(1);
        assertThat(heap.size()).isZero();
    }
}
