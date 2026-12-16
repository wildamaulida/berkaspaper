package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import org.junit.jupiter.api.Test;

class QueueTest {
    @Test
    void enforcesCapacityAndWrapsAroundInFifoOrder() {
        Queue<String> queue = new Queue<>(3);

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.isFull()).isFalse();
        assertThat(queue.insert("a")).isTrue();
        assertThat(queue.insert("b")).isTrue();
        assertThat(queue.insert("c")).isTrue();
        assertThat(queue.isFull()).isTrue();
        assertThat(queue.insert("d")).isFalse();
        assertThat(queue.peekFront()).isEqualTo("a");
        assertThat(queue.peekRear()).isEqualTo("c");
        assertThat(queue.remove()).isEqualTo("a");
        assertThat(queue.insert("d")).isTrue();
        assertThat(queue.toString()).isEqualTo("[b, c, d]");
        assertThat(queue.getSize()).isEqualTo(3);
        assertThat(queue.remove()).isEqualTo("b");
        assertThat(queue.remove()).isEqualTo("c");
        assertThat(queue.remove()).isEqualTo("d");
        assertThat(queue.toString()).isEqualTo("[]");
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void rejectsNonpositiveCapacityAndPeekingOrRemovingWhenEmpty() {
        assertThatIllegalArgumentException().isThrownBy(() -> new Queue<>(0));
        Queue<Integer> queue = new Queue<>();
        assertThatIllegalStateException().isThrownBy(queue::remove);
        assertThatIllegalStateException().isThrownBy(queue::peekFront);
        assertThatIllegalStateException().isThrownBy(queue::peekRear);
    }
}
