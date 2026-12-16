package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CreateAndDetectLoopTest {
    @Test
    void detectsAcyclicNullAndSingleNodeLists() {
        assertThat(CreateAndDetectLoop.detectLoop(null)).isFalse();
        CreateAndDetectLoop.Node one = new CreateAndDetectLoop.Node(1);
        assertThat(CreateAndDetectLoop.detectLoop(one)).isFalse();
        one.next = new CreateAndDetectLoop.Node(2);
        assertThat(CreateAndDetectLoop.detectLoop(one)).isFalse();
    }

    @Test
    void createsLoopsBetweenOneBasedPositionsAndIgnoresInvalidPositions() {
        CreateAndDetectLoop.Node head = chain(1, 2, 3, 4);
        CreateAndDetectLoop.createLoop(head, 2, 4);
        assertThat(CreateAndDetectLoop.detectLoop(head)).isTrue();

        CreateAndDetectLoop.Node acyclic = chain(1, 2, 3);
        CreateAndDetectLoop.createLoop(acyclic, 0, 2);
        assertThat(CreateAndDetectLoop.detectLoop(acyclic)).isFalse();
        CreateAndDetectLoop.createLoop(acyclic, 9, 2);
        assertThat(CreateAndDetectLoop.detectLoop(acyclic)).isFalse();
        CreateAndDetectLoop.createLoop(null, 2, 1);
        assertThat(CreateAndDetectLoop.detectLoop(null)).isFalse();
    }

    private static CreateAndDetectLoop.Node chain(int... values) {
        CreateAndDetectLoop.Node head = null;
        CreateAndDetectLoop.Node tail = null;
        for (int value : values) {
            CreateAndDetectLoop.Node node = new CreateAndDetectLoop.Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }
}
