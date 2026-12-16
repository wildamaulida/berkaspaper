package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class DequeTest {
    @Test
    void supportsInsertionAndRemovalFromBothEnds() {
        Deque<Integer> deque = new Deque<>();

        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.peekFirst()).isNull();
        assertThat(deque.peekLast()).isNull();
        assertThat(deque.toString()).isEqualTo("Head ->  <- Tail");
        deque.addFirst(2);
        deque.addFirst(1);
        deque.addLast(3);
        assertThat(deque.size()).isEqualTo(3);
        assertThat(deque.peekFirst()).isEqualTo(1);
        assertThat(deque.peekLast()).isEqualTo(3);
        assertThat(deque.toString()).isEqualTo("Head -> 1 <-> 2 <-> 3 <- Tail");

        assertThat(deque.pollLast()).isEqualTo(3);
        assertThat(deque.pollFirst()).isEqualTo(1);
        assertThat(deque.pollFirst()).isEqualTo(2);
        assertThat(deque.isEmpty()).isTrue();
        assertThat(deque.size()).isZero();
    }

    @Test
    void removesSingletonAndRejectsRemovalFromEmptyDeque() {
        Deque<String> deque = new Deque<>();
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(deque::pollFirst);
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(deque::pollLast);

        deque.addLast("only");
        assertThat(deque.pollFirst()).isEqualTo("only");
        deque.addFirst("again");
        assertThat(deque.pollLast()).isEqualTo("again");
        assertThat(deque.size()).isZero();
    }

    @Test
    void mainDemonstrationPrintsItsInsertionRemovalAndFinalStates() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        try {
            System.setOut(new PrintStream(output));
            Deque.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        ArrayList<Integer> initialValues = new ArrayList<>();
        for (int value = 20; value >= 0; value--) {
            initialValues.add(value);
        }
        for (int value = 21; value <= 41; value++) {
            initialValues.add(value);
        }

        ArrayList<Integer> afterThreeRemovals = new ArrayList<>(initialValues.subList(2, initialValues.size() - 1));
        ArrayList<String> expectedLines = new ArrayList<>();
        expectedLines.add(dequeLine(initialValues));
        expectedLines.add("Size: 42");
        expectedLines.add("");
        expectedLines.add(dequeLine(afterThreeRemovals));
        expectedLines.add("Size: 39");
        expectedLines.add("");
        for (int value = 18; value >= 0; value--) {
            expectedLines.add("Removing: " + value);
        }
        expectedLines.add("Removing: 21");
        for (int value = 40; value >= 22; value--) {
            expectedLines.add("Removing: " + value);
        }
        expectedLines.add("Head ->  <- Tail");
        expectedLines.add("0");

        assertThat(output.toString().lines()).containsExactlyElementsOf(expectedLines);
    }

    private static String dequeLine(ArrayList<Integer> values) {
        String elements = values.stream().map(String::valueOf).collect(Collectors.joining(" <-> "));
        return "Head -> " + elements + " <- Tail";
    }
}
