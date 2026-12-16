package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class MinMaxHeapTest {

    @Test
    void minHeapBuildsInsertsDeletesAndExtractsInSortedOrder() throws EmptyHeapException {
        List<HeapElement> input = new ArrayList<>(Arrays.asList(element(8), null, element(2), element(5), element(2), element(-1)));
        MinHeap heap = new MinHeap(input);
        List<Double> expected = new ArrayList<>(List.of(8.0, 2.0, 5.0, 2.0, -1.0));
        Collections.sort(expected);

        assertThat(heap.size()).isEqualTo(expected.size());
        assertThat(heap.getElement(1).getKey()).isEqualTo(-1.0);
        heap.insertElement(element(0));
        expected.add(0.0);
        Collections.sort(expected);

        assertThat(heap.getElement()).extracting(HeapElement::getKey).isEqualTo(expected.remove(0));
        assertThat(heap.size()).isEqualTo(expected.size());
        assertThat(heap.getElement(1).getKey()).isEqualTo(expected.get(0));
        double deletedKey = heap.getElement(2).getKey();
        heap.deleteElement(2);
        expected.remove(deletedKey);
        assertMinHeapDrain(heap, expected);

        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThatThrownBy(heap::getElement).isInstanceOf(EmptyHeapException.class);
        assertThatThrownBy(() -> heap.deleteElement(1)).isInstanceOf(EmptyHeapException.class);
    }

    @Test
    void maxHeapBuildsInsertsDeletesAndExtractsInReverseSortedOrder() throws EmptyHeapException {
        MaxHeap heap = new MaxHeap(Arrays.asList(element(8), null, element(2), element(5), element(2), element(-1)));
        List<Double> expected = new ArrayList<>(List.of(8.0, 2.0, 5.0, 2.0, -1.0));
        Collections.sort(expected, Collections.reverseOrder());

        assertThat(heap.size()).isEqualTo(expected.size());
        assertThat(heap.getElement(1).getKey()).isEqualTo(8.0);
        heap.insertElement(element(10));
        expected.add(10.0);
        Collections.sort(expected, Collections.reverseOrder());

        assertThat(heap.getElement()).extracting(HeapElement::getKey).isEqualTo(expected.remove(0));
        assertThat(heap.size()).isEqualTo(expected.size());
        assertThat(heap.getElement(1).getKey()).isEqualTo(expected.get(0));
        double deletedKey = heap.getElement(2).getKey();
        heap.deleteElement(2);
        expected.remove(deletedKey);
        assertMaxHeapDrain(heap, expected);

        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThatThrownBy(heap::getElement).isInstanceOf(EmptyHeapException.class);
        assertThatThrownBy(() -> heap.deleteElement(1)).isInstanceOf(EmptyHeapException.class);
    }

    @Test
    void validatesConstructionInsertionAndIndexes() throws EmptyHeapException {
        assertThatThrownBy(() -> new MinHeap(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new MaxHeap(null)).isInstanceOf(IllegalArgumentException.class);
        MinHeap minHeap = new MinHeap(List.of());
        MaxHeap maxHeap = new MaxHeap(List.of());
        assertThatThrownBy(() -> minHeap.getElement(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> maxHeap.getElement(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> minHeap.insertElement(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> maxHeap.insertElement(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> minHeap.deleteElement(0)).isInstanceOf(EmptyHeapException.class);
        assertThatThrownBy(() -> maxHeap.deleteElement(0)).isInstanceOf(EmptyHeapException.class);

        MinHeap singleton = new MinHeap(List.of(element(4)));
        MaxHeap maxSingleton = new MaxHeap(List.of(element(4)));
        assertThat(singleton.getElement().getKey()).isEqualTo(4.0);
        assertThat(maxSingleton.getElement().getKey()).isEqualTo(4.0);
        assertThat(singleton.isEmpty()).isTrue();
        assertThat(maxSingleton.isEmpty()).isTrue();
    }

    @Test
    void maxHeapifiesUnorderedInputAndDrainsAfterDeletingAnInternalElement() throws EmptyHeapException {
        List<Double> expected = new ArrayList<>(List.of(1.0, 9.0, 3.0, 8.0, 2.0, 7.0, 4.0, 6.0, 5.0));
        MaxHeap heap = new MaxHeap(List.of(element(1), element(9), element(3), element(8), element(2), element(7), element(4), element(6), element(5)));
        assertThat(heap.getElement(1).getKey()).isEqualTo(9.0);

        double deletedKey = heap.getElement(4).getKey();
        heap.deleteElement(4);
        expected.remove(deletedKey);
        Collections.sort(expected, Collections.reverseOrder());

        assertMaxHeapDrain(heap, expected);
    }

    private static HeapElement element(double key) {
        return new HeapElement(key, "key-" + key);
    }

    private static void assertMinHeapDrain(MinHeap heap, List<Double> expected) throws EmptyHeapException {
        int remaining = expected.size();
        for (double key : expected) {
            assertThat(heap.getElement().getKey()).isEqualTo(key);
            assertThat(heap.size()).isEqualTo(--remaining);
        }
        assertThat(heap.size()).isZero();
    }

    private static void assertMaxHeapDrain(MaxHeap heap, List<Double> expected) throws EmptyHeapException {
        int remaining = expected.size();
        for (double key : expected) {
            assertThat(heap.getElement().getKey()).isEqualTo(key);
            assertThat(heap.size()).isEqualTo(--remaining);
        }
        assertThat(heap.size()).isZero();
    }
}
