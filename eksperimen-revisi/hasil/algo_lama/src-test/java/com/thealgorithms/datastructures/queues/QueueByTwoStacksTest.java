package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class QueueByTwoStacksTest {
    @Test
    void shouldMatchLinkedListAcrossStackTransfersAndEmptyBoundaries() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        LinkedList<Integer> model = new LinkedList<>();

        assertThat(queue.size()).isZero();
        assertThatThrownBy(queue::get).isInstanceOf(NoSuchElementException.class).hasMessage("Queue is empty");
        for (int value : new int[] {2, -4, 9}) {
            queue.put(value);
            model.add(value);
        }
        assertThat(queue.get()).isEqualTo(model.removeFirst());
        assertThat(queue.size()).isEqualTo(model.size());
        queue.put(7);
        model.add(7);
        assertThat(queue.get()).isEqualTo(model.removeFirst());
        assertThat(queue.get()).isEqualTo(model.removeFirst());
        assertThat(queue.get()).isEqualTo(model.removeFirst());
        assertThat(queue.size()).isZero();
        assertThatThrownBy(queue::get).isInstanceOf(NoSuchElementException.class).hasMessage("Queue is empty");
    }

    @Test
    void shouldCharacterizeToStringDrainingPendingElements() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        queue.put(1);
        queue.put(2);

        assertThat(queue.toString()).isEqualTo("Queue([2, 1])");
        assertThat(queue.size()).isZero();
    }

    @Tag("suspected-bug")
    @Test
    void shouldNotMutateQueueWhenConvertingItToString() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        queue.put(1);
        queue.put(2);

        assertThat(queue.toString()).isEqualTo("Queue([1, 2])");
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(1);
    }
}
