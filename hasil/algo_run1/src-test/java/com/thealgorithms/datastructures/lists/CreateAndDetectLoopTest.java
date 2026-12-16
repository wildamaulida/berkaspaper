package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CreateAndDetectLoopTest {
    @Test
    void detectsAcyclicAndCreatedLoops() {
        CreateAndDetectLoop.Node first = new CreateAndDetectLoop.Node(1);
        first.next = new CreateAndDetectLoop.Node(2);
        first.next.next = new CreateAndDetectLoop.Node(3);
        first.next.next.next = new CreateAndDetectLoop.Node(4);

        assertThat(CreateAndDetectLoop.detectLoop(null)).isFalse();
        assertThat(CreateAndDetectLoop.detectLoop(first)).isFalse();
        CreateAndDetectLoop.createLoop(first, 2, 4);
        assertThat(CreateAndDetectLoop.detectLoop(first)).isTrue();
    }

    @Test
    void ignoresZeroOrOutOfRangeLoopPositions() {
        CreateAndDetectLoop.Node first = new CreateAndDetectLoop.Node(1);
        first.next = new CreateAndDetectLoop.Node(2);

        CreateAndDetectLoop.createLoop(first, 0, 2);
        CreateAndDetectLoop.createLoop(first, 1, 0);
        CreateAndDetectLoop.createLoop(first, 1, 3);
        assertThat(CreateAndDetectLoop.detectLoop(first)).isFalse();
    }
}
