package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

final class HeapTest {
    @Test
    void shouldProvideCommonExtractionAndInsertionContractForBothHeapOrders() throws EmptyHeapException {
        Heap minHeap = new MinHeap(new ArrayList<>());
        Heap maxHeap = new MaxHeap(new ArrayList<>());
        for (int value : new int[] {5, -2, 9}) {
            minHeap.insertElement(new HeapElement(value));
            maxHeap.insertElement(new HeapElement(value));
        }

        assertThat(minHeap.getElement().getKey()).isEqualTo(-2);
        assertThat(maxHeap.getElement().getKey()).isEqualTo(9);
    }
}
