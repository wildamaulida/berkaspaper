package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QueueTest {

    @Test
    void wrapsAroundAndMaintainsFifoContents() {
        Queue<Integer> queue = new Queue<>(3);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
        assertThatThrownBy(queue::remove).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::peekFront).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(queue::peekRear).isInstanceOf(IllegalStateException.class);

        assertThat(queue.insert(1)).isTrue();
        assertThat(queue.getSize()).isEqualTo(1);
        assertThat(queue.peekFront()).isEqualTo(1);
        assertThat(queue.peekRear()).isEqualTo(1);
        assertThat(queue.insert(2)).isTrue();
        assertThat(queue.insert(3)).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.getSize()).isEqualTo(3);
        assertThat(queue.toString()).isEqualTo("[1, 2, 3]");
        assertThat(queue.insert(4)).isFalse();

        assertThat(queue.remove()).isEqualTo(1);
        assertThat(queue.getSize()).isEqualTo(2);
        assertThat(queue.peekFront()).isEqualTo(2);
        assertThat(queue.remove()).isEqualTo(2);
        assertThat(queue.getSize()).isEqualTo(1);
        assertThat(queue.insert(4)).isTrue();
        assertThat(queue.getSize()).isEqualTo(2);
        assertThat(queue.insert(5)).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.toString()).isEqualTo("[3, 4, 5]");
        assertThat(queue.remove()).isEqualTo(3);
        assertThat(queue.getSize()).isEqualTo(2);
        assertThat(queue.remove()).isEqualTo(4);
        assertThat(queue.getSize()).isEqualTo(1);
        assertThat(queue.remove()).isEqualTo(5);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.getSize()).isZero();
        assertThat(queue.toString()).isEqualTo("[]");
    }

    @Test
    void rejectsNonPositiveCapacityAndAcceptsNullElements() {
        assertThatThrownBy(() -> new Queue<>(0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Queue<>(-1)).isInstanceOf(IllegalArgumentException.class);

        Queue<String> queue = new Queue<>(1);
        assertThat(queue.insert(null)).isTrue();
        assertThat(queue.getSize()).isEqualTo(1);
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.peekFront()).isNull();
        assertThat(queue.peekRear()).isNull();
        assertThat(queue.remove()).isNull();
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void defaultConstructorUsesTenSlots() {
        Queue<Integer> queue = new Queue<>();

        for (int value = 0; value < 10; value++) {
            assertThat(queue.insert(value)).isTrue();
            assertThat(queue.getSize()).isEqualTo(value + 1);
        }
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.insert(10)).isFalse();
    }
}
