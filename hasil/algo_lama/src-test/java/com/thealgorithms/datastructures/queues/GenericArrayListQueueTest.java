package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedList;
import org.junit.jupiter.api.Test;

final class GenericArrayListQueueTest {
    @Test
    void shouldMatchLinkedListForAddsPeeksAndPolls() {
        GenericArrayListQueue<Integer> queue = new GenericArrayListQueue<>();
        LinkedList<Integer> model = new LinkedList<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        for (Integer value : new Integer[] {4, -3, 0, 4}) {
            assertThat(queue.add(value)).isTrue();
            model.add(value);
            assertThat(queue.isEmpty()).isFalse();
            assertThat(queue.peek()).isEqualTo(model.peek());
        }
        while (!model.isEmpty()) {
            assertThat(queue.poll()).isEqualTo(model.remove());
            assertThat(queue.peek()).isEqualTo(model.peek());
            assertThat(queue.isEmpty()).isEqualTo(model.isEmpty());
        }
        assertThat(queue.poll()).isNull();
    }

    @Test
    void shouldAcceptNullElementsLikeItsListBackingStore() {
        GenericArrayListQueue<String> queue = new GenericArrayListQueue<>();

        assertThat(queue.add(null)).isTrue();
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.isEmpty()).isTrue();
    }
}
