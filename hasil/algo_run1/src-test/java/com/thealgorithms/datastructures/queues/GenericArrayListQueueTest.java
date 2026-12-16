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
        assertThat(queue.add("first")).isTrue();
        assertThat(queue.add("second")).isTrue();
        assertThat(queue.peek()).isEqualTo("first");
        assertThat(queue.poll()).isEqualTo("first");
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.poll()).isEqualTo("second");
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void permitsNullElements() {
        GenericArrayListQueue<String> queue = new GenericArrayListQueue<>();
        assertThat(queue.add(null)).isTrue();

        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.isEmpty()).isTrue();
    }
}
