package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class CursorLinkedListTest {
    @Test
    void shouldAppendGetIndexAndRemoveByElement() {
        CursorLinkedList<String> list = new CursorLinkedList<>();
        list.append("a");
        list.append("b");
        list.append("c");

        assertThat(list.get(0)).isEqualTo("a");
        assertThat(list.get(2)).isEqualTo("c");
        assertThat(list.get(-1)).isNull();
        assertThat(list.get(3)).isNull();
        assertThat(list.indexOf("b")).isEqualTo(1);
        assertThat(list.indexOf("missing")).isEqualTo(-1);

        list.remove("b");
        assertThat(list.get(1)).isEqualTo("c");
        list.removeByIndex(0);
        list.removeByIndex(-1);
        assertThat(list.get(0)).isEqualTo("c");
    }

    @Test
    void shouldRejectNullAndHandleEmptyIndexLookup() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();

        assertThatThrownBy(() -> list.append(null))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(null))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.indexOf(null))
            .isInstanceOf(NullPointerException.class);
        assertThat(list.indexOf(1)).isEqualTo(-1);
        list.removeByIndex(0);
    }

    @Test
    void shouldRemoveHeadAndTailAndReuseReleasedStorage() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        list.append(1);
        list.append(2);
        list.append(3);

        list.remove(1);
        list.removeByIndex(1);
        assertThat(list.get(0)).isEqualTo(2);
        assertThat(list.get(1)).isNull();
        list.append(4);
        assertThat(list.indexOf(4)).isEqualTo(1);
        list.remove(2);
        assertThat(list.get(0)).isEqualTo(4);
    }

    @Test
    void shouldExposeCurrentBehaviorWhenRemovingAnAbsentValue() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        list.append(1);
        list.append(2);

        list.remove(3);

        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isNull();
    }

    @Tag("suspected-bug")
    @Test
    void shouldPreserveCountWhenRemovingAnAbsentValue() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        list.append(1);
        list.append(2);

        list.remove(3);

        assertThat(list.get(1)).isEqualTo(2);
    }

    @Test
    void shouldPrintEmptyAndPopulatedListsAndRejectCapacityOverflow() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            list.printList();
            list.append(1);
            list.append(2);
            list.printList();
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString()).isEqualTo("1" + System.lineSeparator() + "2" + System.lineSeparator());

        CursorLinkedList<Integer> full = new CursorLinkedList<>();
        for (int i = 0; i < 99; i++) {
            full.append(i);
        }
        assertThatThrownBy(() -> full.append(100)).isInstanceOf(OutOfMemoryError.class);
    }
}
