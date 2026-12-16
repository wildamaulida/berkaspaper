package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import org.junit.jupiter.api.Test;

class CircularQueueTest {
    @Test
    void wrapsAroundAndMaintainsFifoOrderAtCapacity() {
        CircularQueue<Integer> queue = new CircularQueue<>(3);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peek()).isEqualTo(1);
        assertThatIllegalStateException().isThrownBy(() -> queue.enQueue(4));

        assertThat(queue.deQueue()).isEqualTo(1);
        queue.enQueue(4);
        assertThat(queue.deQueue()).isEqualTo(2);
        assertThat(queue.deQueue()).isEqualTo(3);
        assertThat(queue.deQueue()).isEqualTo(4);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
    }

    @Test
    void rejectsInvalidCapacityAndEmptyOperationsAndCanDeleteContents() {
        assertThatIllegalArgumentException().isThrownBy(() -> new CircularQueue<>(0));
        CircularQueue<String> queue = new CircularQueue<>(1);
        assertThatIllegalStateException().isThrownBy(queue::deQueue);
        assertThatIllegalStateException().isThrownBy(queue::peek);

        queue.enQueue("item");
        queue.deleteQueue();
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
    }
}
