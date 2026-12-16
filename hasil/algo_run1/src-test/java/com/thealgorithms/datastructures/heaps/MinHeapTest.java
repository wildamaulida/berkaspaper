package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class MinHeapTest {
    @Test
    void heapifiesInsertsAndExtractsMinimums() throws EmptyHeapException {
        HeapElement two = new HeapElement(2, "two");
        MinHeap heap = new MinHeap(Arrays.asList(new HeapElement(7), null, two, new HeapElement(-1)));
        assertThat(heap.size()).isEqualTo(3);
        assertThat(heap.isEmpty()).isFalse();
        assertThat(heap.getElement(1)).isEqualTo(new HeapElement(-1));
        heap.insertElement(new HeapElement(0, "zero"));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(-1));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(0, "zero"));
        assertThat(heap.getElement()).isEqualTo(two);
        assertThat(heap.getElement()).isEqualTo(new HeapElement(7));
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThatThrownBy(heap::getElement).isInstanceOf(EmptyHeapException.class).hasMessageContaining("empty");
    }

    @Test
    void validatesConstructionInsertionAndIndexedAccess() {
        assertThatIllegalArgumentException().isThrownBy(() -> new MinHeap(null));
        MinHeap heap = new MinHeap(List.of(new HeapElement(1), new HeapElement(4), new HeapElement(3)));
        assertThatThrownBy(() -> heap.getElement(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> heap.getElement(4)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatIllegalArgumentException().isThrownBy(() -> heap.insertElement(null));
        assertThat(heap.getElement(1).getKey()).isEqualTo(1);
    }

    @Test
    void deletesAtArbitraryPositionsAndChecksEmptyBeforeIndex() throws EmptyHeapException {
        MinHeap heap = new MinHeap(List.of(new HeapElement(1), new HeapElement(3), new HeapElement(2), new HeapElement(8), new HeapElement(5)));
        heap.deleteElement(2);
        assertThat(heap.size()).isEqualTo(4);
        assertThat(heap.getElement()).isEqualTo(new HeapElement(1));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(2));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(5));
        assertThat(heap.getElement()).isEqualTo(new HeapElement(8));

        assertThatThrownBy(() -> heap.deleteElement(0)).isInstanceOf(EmptyHeapException.class).hasMessageContaining("empty");
        MinHeap singleton = new MinHeap(List.of(new HeapElement(9)));
        assertThatThrownBy(() -> singleton.deleteElement(2)).isInstanceOf(IndexOutOfBoundsException.class);
        singleton.deleteElement(1);
        assertThat(singleton.isEmpty()).isTrue();
    }
}
