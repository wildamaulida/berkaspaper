package com.thealgorithms.datastructures.queues;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DequeTest {

    @Test
    void addsAndRemovesAtBothEnds() {
        Deque<Integer> deque = new Deque<>();

        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.size()).isZero();
        assertThat(deque.peekFirst()).isNull();
        assertThat(deque.peekLast()).isNull();
        assertThat(deque.toString()).isEqualTo("Head ->  <- Tail");
        assertThatThrownBy(deque::pollFirst).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(deque::pollLast).isInstanceOf(NoSuchElementException.class);

        deque.addFirst(2);
        assertThat(deque.size()).isEqualTo(1);
        assertThat(deque.peekFirst()).isEqualTo(2);
        assertThat(deque.peekLast()).isEqualTo(2);
        assertThat(deque.toString()).isEqualTo("Head -> 2 <- Tail");

        deque.addFirst(1);
        assertThat(deque.size()).isEqualTo(2);
        deque.addLast(3);
        assertThat(deque.size()).isEqualTo(3);
        assertThat(deque.peekFirst()).isEqualTo(1);
        assertThat(deque.peekLast()).isEqualTo(3);
        assertThat(deque.toString()).isEqualTo("Head -> 1 <-> 2 <-> 3 <- Tail");

        assertThat(deque.pollLast()).isEqualTo(3);
        assertThat(deque.size()).isEqualTo(2);
        assertThat(deque.pollFirst()).isEqualTo(1);
        assertThat(deque.size()).isEqualTo(1);
        assertThat(deque.pollLast()).isEqualTo(2);
        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.size()).isZero();

        deque.addLast(4);
        assertThat(deque.size()).isEqualTo(1);
        assertThat(deque.peekFirst()).isEqualTo(4);
        assertThat(deque.pollFirst()).isEqualTo(4);
        assertThat(deque.isEmpty()).isTrue();
    }

    @Test
    void demoRunsToCompletion() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        try (PrintStream capturedOutput = new PrintStream(output)) {
            System.setOut(capturedOutput);
            Deque.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        assertThat(output.toString()).contains("Size: 42", "Head ->");
    }
}
