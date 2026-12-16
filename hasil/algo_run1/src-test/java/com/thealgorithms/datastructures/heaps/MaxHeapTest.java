package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class MaxHeapTest {
    @Test
    void heapifiesInsertsAndExtractsMaximums() throws EmptyHeapException {
        HeapElement six = new HeapElement(6, "six");
        MaxHeap heap = new MaxHeap(Arrays.asList(new HeapElement(3), null, six, new HeapElement(-1)));
        assertThat(heap.size()).isEqualTo(3);
        assertThat(heap.getElement(1)).isEqualTo(six);
        heap.insertElement(new HeapElement(9, "nine"));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(9, "nine"));
        assertThat(heap.getElement()).isEqualTo(six);
        assertThat(heap.getElement()).isEqualTo(new HeapElement(3));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(-1));
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThatThrownBy(heap::getElement).isInstanceOf(EmptyHeapException.class).hasMessageContaining("empty");
    }

    @Test
    void validatesConstructionInsertionAndIndexedAccess() {
        assertThatIllegalArgumentException().isThrownBy(() -> new MaxHeap(null));
        MaxHeap heap = new MaxHeap(List.of(new HeapElement(2), new HeapElement(8), new HeapElement(5)));
        assertThatThrownBy(() -> heap.getElement(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> heap.getElement(4)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatIllegalArgumentException().isThrownBy(() -> heap.insertElement(null));
        assertThat(heap.getElement(1).getKey()).isEqualTo(8);
    }

    @Test
    void deletesAtArbitraryPositionsAndChecksEmptyBeforeIndex() throws EmptyHeapException {
        MaxHeap heap = new MaxHeap(List.of(new HeapElement(9), new HeapElement(7), new HeapElement(8), new HeapElement(2), new HeapElement(5)));
        heap.deleteElement(2);
        assertThat(heap.size()).isEqualTo(4);
        assertThat(heap.getElement()).isEqualTo(new HeapElement(9));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(8));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(5));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(2));

        assertThatThrownBy(() -> heap.deleteElement(0)).isInstanceOf(EmptyHeapException.class).hasMessageContaining("empty");
        MaxHeap singleton = new MaxHeap(List.of(new HeapElement(9)));
        assertThatThrownBy(() -> singleton.deleteElement(2)).isInstanceOf(IndexOutOfBoundsException.class);
        singleton.deleteElement(1);
        assertThat(singleton.isEmpty()).isTrue();
    }

    @Test
    void deletingRootRestoresOrderUsingTheLargerChild() throws EmptyHeapException {
        MaxHeap leftChildHeap = new MaxHeap(List.of(new HeapElement(10), new HeapElement(8), new HeapElement(7), new HeapElement(1)));
        leftChildHeap.deleteElement(1);
        assertThat(leftChildHeap.getElement()).isEqualTo(new HeapElement(8));
        assertThat(leftChildHeap.getElement()).isEqualTo(new HeapElement(7));
        assertThat(leftChildHeap.getElement()).isEqualTo(new HeapElement(1));

        MaxHeap rightChildHeap = new MaxHeap(List.of(new HeapElement(10), new HeapElement(7), new HeapElement(9), new HeapElement(1), new HeapElement(2), new HeapElement(8)));
        rightChildHeap.deleteElement(1);
        assertThat(rightChildHeap.getElement()).isEqualTo(new HeapElement(9));
        assertThat(rightChildHeap.getElement()).isEqualTo(new HeapElement(8));
        assertThat(rightChildHeap.getElement()).isEqualTo(new HeapElement(7));
        assertThat(rightChildHeap.getElement()).isEqualTo(new HeapElement(2));
        assertThat(rightChildHeap.getElement()).isEqualTo(new HeapElement(1));

        MaxHeap multipleLevelHeap = new MaxHeap(List.of(new HeapElement(100), new HeapElement(90), new HeapElement(80), new HeapElement(70), new HeapElement(60), new HeapElement(50), new HeapElement(40), new HeapElement(1)));
        multipleLevelHeap.deleteElement(1);
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(90));
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(80));
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(70));
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(60));
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(50));
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(40));
        assertThat(multipleLevelHeap.getElement()).isEqualTo(new HeapElement(1));

        MaxHeap upwardHeap = new MaxHeap(List.of(new HeapElement(100), new HeapElement(50), new HeapElement(90), new HeapElement(49), new HeapElement(48), new HeapElement(89), new HeapElement(88)));
        upwardHeap.deleteElement(4);
        assertThat(upwardHeap.getElement()).isEqualTo(new HeapElement(100));
        assertThat(upwardHeap.getElement()).isEqualTo(new HeapElement(90));
        assertThat(upwardHeap.getElement()).isEqualTo(new HeapElement(89));
        assertThat(upwardHeap.getElement()).isEqualTo(new HeapElement(88));
        assertThat(upwardHeap.getElement()).isEqualTo(new HeapElement(50));
        assertThat(upwardHeap.getElement()).isEqualTo(new HeapElement(48));
    }
}
