package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class QueueTest {

    @Test
    void wrapsAroundAndMaintainsFifoOrderAndFrontRearState() {
        Queue<Integer> queue = new Queue<>(3);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.getSize()).isZero();
        assertThat(queue).hasToString("[]");
        assertThatThrownBy(queue::remove).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::peekFront).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::peekRear).isInstanceOf(IllegalStateException.class);

        assertThat(queue.insert(1)).isTrue();
        assertThat(queue.insert(2)).isTrue();
        assertThat(queue.insert(3)).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.getSize()).isEqualTo(3);
        assertThat(queue.peekFront()).isEqualTo(1);
        assertThat(queue.peekRear()).isEqualTo(3);
        assertThat(queue.insert(4)).isFalse();

        assertThat(queue.remove()).isEqualTo(1);
        assertThat(queue.insert(4)).isTrue();
        assertThat(queue).hasToString("[2, 3, 4]");
        assertThat(queue.peekRear()).isEqualTo(4);
        assertThat(queue.remove()).isEqualTo(2);
        assertThat(queue.remove()).isEqualTo(3);
        assertThat(queue.remove()).isEqualTo(4);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
    }

    @Test
    void validatesCapacityAndSupportsDefaultCapacity() {
        assertThatThrownBy(() -> new Queue<>(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Queue<>(-1)).isInstanceOf(IllegalArgumentException.class);

        Queue<Integer> queue = new Queue<>();
        for (int value = 0; value < 10; value++) {
            assertThat(queue.insert(value)).isTrue();
        }
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.getSize()).isEqualTo(10);
        assertThat(queue.insert(10)).isFalse();
    }
}
