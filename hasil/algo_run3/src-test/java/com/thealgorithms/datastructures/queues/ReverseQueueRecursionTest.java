package com.thealgorithms.datastructures.queues;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ReverseQueueRecursionTest {

    @Test
    void reversesQueueInPlaceAndHandlesEmptyOrNull() {
        Queue<Integer> queue = new ArrayDeque<>(List.of(1, 2, 3, 4));

        ReverseQueueRecursion.reverseQueue(queue);

        assertThat(queue).containsExactly(4, 3, 2, 1);
        assertThat(queue.size()).isEqualTo(4);
        ReverseQueueRecursion.reverseQueue(queue);
        assertThat(queue).containsExactly(1, 2, 3, 4);

        Queue<Integer> emptyQueue = new ArrayDeque<>();
        ReverseQueueRecursion.reverseQueue(emptyQueue);
        assertThat(emptyQueue).isEmpty();
        ReverseQueueRecursion.reverseQueue(null);
    }
}
