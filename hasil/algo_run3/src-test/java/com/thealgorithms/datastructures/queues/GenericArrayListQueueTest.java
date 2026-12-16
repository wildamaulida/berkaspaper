package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GenericArrayListQueueTest {

    @Test
    void followsFifoAndReturnsNullWhenEmpty() {
        GenericArrayListQueue<String> queue = new GenericArrayListQueue<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();

        assertThat(queue.add("one")).isTrue();
        assertThat(queue.add("two")).isTrue();
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.peek()).isEqualTo("one");
        assertThat(queue.poll()).isEqualTo("one");
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.peek()).isEqualTo("two");
        assertThat(queue.poll()).isEqualTo("two");
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
    }

    @Test
    void permitsNullElementsAndTracksThemAsPresent() {
        GenericArrayListQueue<String> queue = new GenericArrayListQueue<>();

        assertThat(queue.add(null)).isTrue();
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.isEmpty()).isTrue();
    }
}
