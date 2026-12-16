package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CreateAndDetectLoopTest {
    @Test
    void detectsNoCycleAndCreatesCyclesBetweenValidOneBasedPositions() {
        CreateAndDetectLoop.Node first = new CreateAndDetectLoop.Node(1);
        first.next = new CreateAndDetectLoop.Node(2);
        first.next.next = new CreateAndDetectLoop.Node(3);
        first.next.next.next = new CreateAndDetectLoop.Node(4);

        assertThat(CreateAndDetectLoop.detectLoop(null)).isFalse();
        assertThat(CreateAndDetectLoop.detectLoop(first)).isFalse();
        CreateAndDetectLoop.createLoop(first, 2, 4);
        assertThat(CreateAndDetectLoop.detectLoop(first)).isTrue();

        CreateAndDetectLoop.Node selfLoop = new CreateAndDetectLoop.Node(9);
        CreateAndDetectLoop.createLoop(selfLoop, 1, 1);
        assertThat(CreateAndDetectLoop.detectLoop(selfLoop)).isTrue();
    }

    @Test
    void invalidOrZeroPositionsDoNotCreateALoop() {
        CreateAndDetectLoop.Node first = new CreateAndDetectLoop.Node(1);
        first.next = new CreateAndDetectLoop.Node(2);
        CreateAndDetectLoop.createLoop(first, 0, 1);
        assertThat(CreateAndDetectLoop.detectLoop(first)).isFalse();
        CreateAndDetectLoop.createLoop(null, 1, 1);
        assertThat(CreateAndDetectLoop.detectLoop(null)).isFalse();
        CreateAndDetectLoop.createLoop(first, 4, 2);
        assertThat(CreateAndDetectLoop.detectLoop(first)).isFalse();
    }
}
