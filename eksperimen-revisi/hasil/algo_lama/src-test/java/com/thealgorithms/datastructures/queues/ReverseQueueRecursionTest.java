package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedList;
import java.util.Queue;
import org.junit.jupiter.api.Test;

final class ReverseQueueRecursionTest {
    @Test
    void shouldReverseLinkedListModeledQueuesInPlace() {
        Queue<Integer> queue = new LinkedList<>();
        queue.addAll(java.util.List.of(3, -1, 8, 3));

        ReverseQueueRecursion.reverseQueue(queue);

        assertThat(queue).containsExactly(3, 8, -1, 3);
    }

    @Test
    void shouldLeaveEmptyAndNullQueuesUnchanged() {
        Queue<String> queue = new LinkedList<>();

        ReverseQueueRecursion.reverseQueue(queue);
        ReverseQueueRecursion.reverseQueue(null);

        assertThat(queue).isEmpty();
    }
}
