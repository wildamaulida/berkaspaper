package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinPriorityQueueTest {

    @Test
    void insertsPeeksAndDeletesInSortedOrderUntilEmpty() {
        MinPriorityQueue queue = new MinPriorityQueue(6);
        List<Integer> values = List.of(8, 3, 3, -1, 7, 0);
        List<Integer> reference = new ArrayList<>();
        for (int value : values) {
            queue.insert(value);
            reference.add(value);
            assertThat(queue.peek()).isEqualTo(Collections.min(reference));
        }
        assertThat(queue.isFull()).isTrue();
        assertThatThrownBy(() -> queue.insert(9)).isInstanceOf(IllegalStateException.class);

        Collections.sort(reference);
        for (int value : reference) {
            assertThat(queue.peek()).isEqualTo(value);
            assertThat(queue.delete()).isEqualTo(value);
        }
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThatThrownBy(queue::peek).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::delete).isInstanceOf(IllegalStateException.class);
    }

    @Test
    @Tag("suspected-bug")
    void printsCurrentHeapAndHeapSortDrainsIt() {
        MinPriorityQueue queue = new MinPriorityQueue(4);
        queue.insert(3);
        queue.insert(1);
        queue.insert(2);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            queue.print();
        } finally {
            System.setOut(original);
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo("1 3 2 " + System.lineSeparator());

        queue.heapSort();
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void printsHeapContentsWithoutChangingQueueState() {
        MinPriorityQueue queue = new MinPriorityQueue(4);
        queue.insert(4);
        queue.insert(1);
        queue.insert(3);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            queue.print();
        } finally {
            System.setOut(original);
        }

        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo("1 4 3 " + System.lineSeparator());
        assertThat(queue.peek()).isEqualTo(1);
        assertThat(queue.delete()).isEqualTo(1);
        assertThat(queue.delete()).isEqualTo(3);
        assertThat(queue.delete()).isEqualTo(4);
    }

    @Test
    void heapSortDrainsASingleElement() {
        MinPriorityQueue queue = new MinPriorityQueue(1);
        queue.insert(4);
        queue.heapSort();

        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void supportsZeroCapacityAsAnInitiallyFullQueue() {
        MinPriorityQueue queue = new MinPriorityQueue(0);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThatThrownBy(() -> queue.insert(1)).isInstanceOf(IllegalStateException.class);
    }
}
