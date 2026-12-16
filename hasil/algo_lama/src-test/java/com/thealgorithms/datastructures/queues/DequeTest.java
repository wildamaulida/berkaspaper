package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

final class DequeTest {
    @Test
    void shouldMatchLinkedDequeForBothEndsAndEmptyTransitions() {
        Deque<Integer> deque = new Deque<>();
        java.util.Deque<Integer> model = new ArrayDeque<>();

        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.peekFirst()).isNull();
        assertThat(deque.peekLast()).isNull();
        assertThatThrownBy(deque::pollFirst).isInstanceOf(NoSuchElementException.class).hasMessage("Deque is empty");
        assertThatThrownBy(deque::pollLast).isInstanceOf(NoSuchElementException.class).hasMessage("Deque is empty");

        deque.addFirst(3);
        model.addFirst(3);
        deque.addLast(8);
        model.addLast(8);
        deque.addFirst(-1);
        model.addFirst(-1);
        assertThat(deque.peekFirst()).isEqualTo(model.peekFirst());
        assertThat(deque.peekLast()).isEqualTo(model.peekLast());
        assertThat(deque.size()).isEqualTo(model.size());
        assertThat(deque.toString()).isEqualTo("Head -> -1 <-> 3 <-> 8 <- Tail");

        assertThat(deque.pollLast()).isEqualTo(model.removeLast());
        assertThat(deque.pollFirst()).isEqualTo(model.removeFirst());
        assertThat(deque.pollFirst()).isEqualTo(model.removeFirst());
        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.toString()).isEqualTo("Head ->  <- Tail");
    }

    @Test
    void shouldCaptureAndRestoreMainOutput() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            Deque.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String text = output.toString(StandardCharsets.UTF_8);
        assertThat(text).contains("Size: 42", "Size: 39", "Removing: 18", "Removing: 40");
        assertThat(text.lines().filter(line -> line.startsWith("Removing: ")).count()).isEqualTo(39);
        assertThat(text).endsWith("Head ->  <- Tail" + System.lineSeparator() + "0" + System.lineSeparator());
    }
}
