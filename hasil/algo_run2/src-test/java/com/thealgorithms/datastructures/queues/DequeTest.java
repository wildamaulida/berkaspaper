package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class DequeTest {

    @Test
    void supportsAddingAndRemovingFromBothEnds() {
        Deque<Integer> deque = new Deque<>();
        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.size()).isZero();
        assertThat(deque.peekFirst()).isNull();
        assertThat(deque.peekLast()).isNull();

        deque.addFirst(2);
        deque.addFirst(1);
        deque.addLast(3);
        assertThat(deque.toString()).isEqualTo("Head -> 1 <-> 2 <-> 3 <- Tail");
        assertThat(deque.peekFirst()).isEqualTo(1);
        assertThat(deque.peekLast()).isEqualTo(3);
        assertThat(deque.size()).isEqualTo(3);

        assertThat(deque.pollLast()).isEqualTo(3);
        assertThat(deque.pollFirst()).isEqualTo(1);
        assertThat(deque.peekFirst()).isEqualTo(2);
        assertThat(deque.peekLast()).isEqualTo(2);
        assertThat(deque.size()).isEqualTo(1);
        assertThat(deque.pollFirst()).isEqualTo(2);
        assertThat(deque.isEmpty()).isTrue();
    }

    @Test
    void emptyRemovalsThrowAndSingletonCanBeRemovedFromEitherEnd() {
        Deque<String> deque = new Deque<>();
        assertThatThrownBy(deque::pollFirst).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(deque::pollLast).isInstanceOf(NoSuchElementException.class);

        deque.addLast("first");
        assertThat(deque.pollLast()).isEqualTo("first");
        deque.addFirst("second");
        assertThat(deque.pollFirst()).isEqualTo("second");
        assertThat(deque.size()).isZero();
        assertThat(deque.toString()).isEqualTo("Head ->  <- Tail");
    }

    @Test
    void mainDemonstratesBothEndsAndEmptiesTheDeque() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            Deque.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        assertThat(output.toString(StandardCharsets.UTF_8))
                .contains(
                        "Head -> 20 <-> 19 <-> 18",
                        "<-> 39 <-> 40 <-> 41 <- Tail",
                        "Size: 42",
                        "Size: 39",
                        "Removing: 18",
                        "Removing: 0",
                        "Removing: 21",
                        "Removing: 40",
                        "Head ->  <- Tail");
    }
}
