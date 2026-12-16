package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class CursorLinkedListTest {
    @Test
    void appendsIndexesReadsAndRemovesElements() {
        CursorLinkedList<String> list = new CursorLinkedList<>();
        assertThat(list.indexOf("missing")).isEqualTo(-1);
        assertThat(list.get(0)).isNull();
        list.append("a");
        list.append("b");
        list.append("c");
        assertThat(list.indexOf("b")).isEqualTo(1);
        assertThat(list.indexOf("missing")).isEqualTo(-1);
        assertThat(list.get(0)).isEqualTo("a");
        assertThat(list.get(2)).isEqualTo("c");
        assertThat(list.get(-1)).isNull();
        assertThat(list.get(3)).isNull();

        list.removeByIndex(1);
        assertThat(list.get(1)).isEqualTo("c");
        list.remove("a");
        assertThat(list.get(0)).isEqualTo("c");
        list.removeByIndex(0);
        assertThat(list.get(0)).isNull();
        list.removeByIndex(-1);
    }

    @Test
    void printsEachElementOnItsOwnLine() throws Exception {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            list.printList();
            list.append(3);
            list.append(8);
            list.append(13);
            list.printList();
        } finally {
            System.setOut(original);
        }
        assertThat(output.toString(StandardCharsets.UTF_8))
            .isEqualTo("3" + System.lineSeparator() + "8" + System.lineSeparator() + "13" + System.lineSeparator());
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
    void removingAnAbsentElementMustPreserveTheRemainingEntries() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        list.append(1);
        list.append(2);
        list.remove(99);
        assertThat(list.indexOf(2)).isEqualTo(1);
    }
}
