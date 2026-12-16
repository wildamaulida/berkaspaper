package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GenericArrayListQueueTest {

    @Test
    void addsPeeksAndPollsInFifoOrder() {
        GenericArrayListQueue<String> queue = new GenericArrayListQueue<>();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();

        assertThat(queue.add("one")).isTrue();
        assertThat(queue.add("two")).isTrue();
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.peek()).isEqualTo("one");
        assertThat(queue.poll()).isEqualTo("one");
        assertThat(queue.peek()).isEqualTo("two");
        assertThat(queue.poll()).isEqualTo("two");
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.poll()).isNull();
    }

    @Test
    void acceptsNullElementsWhileTrackingQueueState() {
        GenericArrayListQueue<String> queue = new GenericArrayListQueue<>();

        assertThat(queue.add(null)).isTrue();
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.isEmpty()).isTrue();
    }
}
