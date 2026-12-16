package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HeapTest {
    @Test
    void exposesHeapOperationsThroughTheCommonInterface() throws EmptyHeapException {
        Heap heap = new MinHeap(java.util.List.of());
        assertThat(heap).isInstanceOf(MinHeap.class);
        heap.insertElement(new HeapElement(4));
        heap.insertElement(new HeapElement(1));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(1));
        heap.deleteElement(1);
        assertThat(((MinHeap) heap).isEmpty()).isTrue();
    }
}
