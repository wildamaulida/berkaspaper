package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedList;
import java.util.Queue;
import org.junit.jupiter.api.Test;

class ReverseQueueRecursionTest {
    @Test
    void reversesQueueInPlaceAndHandlesEmptyOrNullQueues() {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);

        ReverseQueueRecursion.reverseQueue(queue);
        assertThat(queue).containsExactly(3, 2, 1);
        ReverseQueueRecursion.reverseQueue(queue);
        assertThat(queue).containsExactly(1, 2, 3);

        Queue<Integer> emptyQueue = new LinkedList<>();
        ReverseQueueRecursion.reverseQueue(emptyQueue);
        ReverseQueueRecursion.reverseQueue(null);
        assertThat(emptyQueue).isEmpty();
    }

    @Test
    void reversesSingleElementQueueWithoutChangingItsContents() {
        Queue<String> queue = new LinkedList<>();
        queue.add("only");

        ReverseQueueRecursion.reverseQueue(queue);

        assertThat(queue).containsExactly("only");
    }
}
