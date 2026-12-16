package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class CreateAndDetectLoopTest {
    @Test
    void shouldDetectAndNotDetectLoops() {
        CreateAndDetectLoop.Node head =
            new CreateAndDetectLoop.Node(1);
        head.next = new CreateAndDetectLoop.Node(2);
        head.next.next = new CreateAndDetectLoop.Node(3);
        assertThat(CreateAndDetectLoop.detectLoop(head)).isFalse();

        CreateAndDetectLoop.createLoop(head, 1, 3);
        assertThat(CreateAndDetectLoop.detectLoop(head)).isTrue();
    }

    @Test
    void shouldIgnoreNullAndInvalidPositions() {
        assertThat(CreateAndDetectLoop.detectLoop(null)).isFalse();
        CreateAndDetectLoop.Node head = new CreateAndDetectLoop.Node(1);
        CreateAndDetectLoop.createLoop(head, 0, 1);
        CreateAndDetectLoop.createLoop(head, 1, 0);
        CreateAndDetectLoop.createLoop(head, 99, 99);
        assertThat(CreateAndDetectLoop.detectLoop(head)).isFalse();
    }

    @Test
    void shouldCreateLoopAtHeadAndIgnoreNullList() {
        CreateAndDetectLoop.createLoop(null, 1, 1);
        CreateAndDetectLoop.Node head = new CreateAndDetectLoop.Node(1);
        head.next = new CreateAndDetectLoop.Node(2);

        CreateAndDetectLoop.createLoop(head, 1, 2);

        assertThat(CreateAndDetectLoop.detectLoop(head)).isTrue();
    }
}
