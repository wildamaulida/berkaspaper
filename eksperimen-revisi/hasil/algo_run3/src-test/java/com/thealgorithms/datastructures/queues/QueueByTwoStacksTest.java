package com.thealgorithms.datastructures.queues;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QueueByTwoStacksTest {

    @Test
    void transfersStacksOnlyWhenNeededAndPreservesFifoOrder() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();

        assertThat(queue.size()).isZero();
        assertThat(queue.toString()).isEqualTo("Queue([])");
        assertThatThrownBy(queue::get).isInstanceOf(NoSuchElementException.class);

        queue.put(1);
        assertThat(queue.size()).isEqualTo(1);
        queue.put(2);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(1);
        assertThat(queue.size()).isEqualTo(1);
        queue.put(3);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.get()).isEqualTo(3);
        assertThat(queue.size()).isZero();
        assertThatThrownBy(queue::get).isInstanceOf(NoSuchElementException.class);

        queue.put(4);
        queue.put(5);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(4);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.get()).isEqualTo(5);
        assertThat(queue.size()).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void stringRepresentationDoesNotReverseQueueOrder() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        queue.put(1);
        queue.put(2);
        queue.put(3);

        assertThat(queue.toString()).isEqualTo("Queue([1, 2, 3])");
    }

    @Test
    @Tag("suspected-bug")
    void stringRepresentationDoesNotConsumeQueuedItems() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        queue.put(1);
        queue.put(2);

        queue.toString();

        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(1);
        assertThat(queue.size()).isEqualTo(1);
    }
}
