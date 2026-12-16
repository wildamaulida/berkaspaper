package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class CursorLinkedListTest {
    @Test
    void appendsGetsSearchesAndRemovesInOrder() {
        CursorLinkedList<String> list = new CursorLinkedList<>();

        assertThat(list.get(0)).isNull();
        assertThat(list.indexOf("missing")).isEqualTo(-1);
        list.append("first");
        list.append("second");
        list.append("third");
        assertThat(list.get(0)).isEqualTo("first");
        assertThat(list.get(2)).isEqualTo("third");
        assertThat(list.indexOf("second")).isEqualTo(1);
        assertThat(list.indexOf("third")).isEqualTo(2);
        assertThat(list.indexOf("missing")).isEqualTo(-1);
        assertThat(list.get(1)).isEqualTo("second");
        assertThat(list.get(-1)).isNull();
        assertThat(list.get(3)).isNull();

        list.removeByIndex(1);
        list.remove("first");
        assertThat(list.get(0)).isEqualTo("third");
        list.removeByIndex(0);
        assertThat(list.get(0)).isNull();
        list.removeByIndex(-1);
        list.removeByIndex(4);
    }

    @Test
    void printsEachElementOnItsOwnLine() {
        CursorLinkedList<String> empty = new CursorLinkedList<>();
        assertOutput(empty, "");
        empty.append("alpha");
        empty.append("beta");
        assertOutput(empty, "alpha" + System.lineSeparator() + "beta" + System.lineSeparator());
    }

    @Test
    void rejectsNullElements() {
        CursorLinkedList<String> list = new CursorLinkedList<>();
        assertThatThrownBy(() -> list.append(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.indexOf(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void removingAbsentElementShouldPreserveExistingEntries() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        list.append(7);
        list.remove(99);

        assertThat(list.get(0)).isEqualTo(7);
    }

    @Test
    void throwsWhenTheFixedCursorSpaceIsExhausted() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        for (int value = 0; value < 99; value++) {
            list.append(value);
        }

        assertThatThrownBy(() -> list.append(99)).isInstanceOf(OutOfMemoryError.class);
    }

    private static void assertOutput(CursorLinkedList<?> list, String expected) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output));
            list.printList();
        } finally {
            System.setOut(original);
        }
        assertThat(output.toString()).isEqualTo(expected);
    }
}
