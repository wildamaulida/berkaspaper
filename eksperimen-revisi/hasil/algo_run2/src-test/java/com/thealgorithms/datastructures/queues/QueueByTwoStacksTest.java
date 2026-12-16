package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.NoSuchElementException;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class QueueByTwoStacksTest {

    @Test
    void transfersStacksAsNeededAndPreservesFifoOrder() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        assertThat(queue.size()).isZero();
        assertThat(queue).hasToString("Queue([])");
        assertThatThrownBy(queue::get).isInstanceOf(NoSuchElementException.class);

        queue.put(1);
        queue.put(2);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(1);
        queue.put(3);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(2);
        assertThat(queue.get()).isEqualTo(3);
        assertThat(queue.size()).isZero();
        assertThatThrownBy(queue::get).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    @Tag("suspected-bug")
    void toStringShowsFifoOrderWithoutChangingQueue() {
        QueueByTwoStacks<Integer> queue = new QueueByTwoStacks<>();
        queue.put(1);
        queue.put(2);

        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(queue.toString()).isEqualTo("Queue([1, 2])");
        softly.assertThat(queue.size()).isEqualTo(2);
        softly.assertAll();
    }
}
