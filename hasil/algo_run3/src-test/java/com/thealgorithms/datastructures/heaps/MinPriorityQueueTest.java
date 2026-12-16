package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinPriorityQueueTest {
    @Test
    void maintainsPriorityAndCapacityAcrossDeterministicOperations() {
        MinPriorityQueue queue = new MinPriorityQueue(4);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThatThrownBy(queue::peek).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::delete).isInstanceOf(IllegalStateException.class);
        queue.insert(7);
        queue.print();
        assertThat(queue.peek()).isEqualTo(7);
        assertThat(queue.isFull()).isFalse();
        queue.insert(2);
        assertThat(queue.peek()).isEqualTo(2);
        queue.insert(5);
        assertThat(queue.peek()).isEqualTo(2);
        queue.insert(-1);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.peek()).isEqualTo(-1);
        assertThatThrownBy(() -> queue.insert(0)).isInstanceOf(IllegalStateException.class);
        assertThat(queue.delete()).isEqualTo(-1);
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.peek()).isEqualTo(2);
        assertThat(queue.delete()).isEqualTo(2);
        assertThat(queue.peek()).isEqualTo(5);
        assertThat(queue.delete()).isEqualTo(5);
        assertThat(queue.peek()).isEqualTo(7);
        assertThat(queue.delete()).isEqualTo(7);
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void heapSortConsumesAllValuesAndPrintsCurrentHeap() {
        MinPriorityQueue queue = new MinPriorityQueue(3);
        queue.insert(4);
        queue.insert(1);
        queue.insert(3);
        queue.print();
        assertThat(queue.peek()).isEqualTo(1);

        queue.heapSort();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
    }
}
