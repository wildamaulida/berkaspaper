package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayDeque;
import java.util.Queue;
import org.junit.jupiter.api.Test;

class ReverseQueueRecursionTest {

    @Test
    void reversesQueueInPlaceAndPreservesItsSize() {
        Queue<String> queue = new ArrayDeque<>();
        queue.add("first");
        queue.add("second");
        queue.add("third");

        ReverseQueueRecursion.reverseQueue(queue);

        assertThat(queue).containsExactly("third", "second", "first");
        assertThat(queue).hasSize(3);
    }

    @Test
    void emptyAndNullQueuesAreNoOps() {
        Queue<Integer> queue = new ArrayDeque<>();

        ReverseQueueRecursion.reverseQueue(queue);
        ReverseQueueRecursion.reverseQueue(null);

        assertThat(queue).isEmpty();
    }
}
