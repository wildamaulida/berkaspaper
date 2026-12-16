package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

class QueueByTwoStacksTest {
    @Test
    void maintainsFifoOrderWhenOperationsAlternateBetweenStacks() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        assertThat(queue.size()).isZero();
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(queue::get);

        queue.put(1);
        queue.put(2);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(1);
        queue.put(3);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(3);
        assertThat(queue.size()).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void stringRepresentationPreservesFrontToBackOrder() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        queue.put(1);
        queue.put(2);

        assertThat(queue.toString()).isEqualTo("Queue([1, 2])");
    }
}
