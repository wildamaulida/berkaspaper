package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinPriorityQueueTest {
    @Test
    void insertsPeeksAndDeletesInAscendingOrder() {
        MinPriorityQueue queue = new MinPriorityQueue(4);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThatIllegalStateException().isThrownBy(queue::peek).withMessageContaining("empty");
        assertThatIllegalStateException().isThrownBy(queue::delete).withMessageContaining("empty");

        queue.insert(8);
        queue.insert(-2);
        queue.insert(5);
        queue.insert(5);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.peek()).isEqualTo(-2);
        assertThatIllegalStateException().isThrownBy(() -> queue.insert(9)).withMessageContaining("full");
        assertThat(queue.delete()).isEqualTo(-2);
        assertThat(queue.peek()).isEqualTo(5);
        assertThat(queue.delete()).isEqualTo(5);
        assertThat(queue.delete()).isEqualTo(5);
        assertThat(queue.delete()).isEqualTo(8);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
    }

    @Test
    void printsCurrentHeap() {
        MinPriorityQueue queue = new MinPriorityQueue(3);
        queue.insert(3);
        queue.insert(1);
        queue.insert(2);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            queue.print();
        } finally {
            System.setOut(original);
        }

        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo("1 3 2 " + System.lineSeparator());
    }

    @Test
    void heapSortOnAnEmptyQueueLeavesItEmpty() {
        MinPriorityQueue queue = new MinPriorityQueue(0);

        queue.heapSort();

        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void heapSortOnASingleElementQueueDeletesThatElement() {
        MinPriorityQueue queue = new MinPriorityQueue(1);
        queue.insert(4);

        queue.heapSort();

        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void heapSortShouldDrainTheQueue() {
        MinPriorityQueue queue = new MinPriorityQueue(3);
        queue.insert(3);
        queue.insert(1);
        queue.insert(2);
        queue.heapSort();
        assertThat(queue.isEmpty()).isTrue();
    }
}
