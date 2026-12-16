package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CursorLinkedListTest {
    @Test
    void appendsSearchesGetsAndRemovesByValueAndPosition() {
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
        assertThat(new CursorLinkedList<String>().indexOf("missing")).isEqualTo(-1);

        list.removeByIndex(1);
        assertThat(list.get(0)).isEqualTo("a");
        assertThat(list.get(1)).isEqualTo("c");
        list.remove("a");
        assertThat(list.get(0)).isEqualTo("c");
        list.removeByIndex(0);
        assertThat(list.get(0)).isNull();
    }

    @Test
    void rejectsNullForOperationsThatRequireAnElement() {
        CursorLinkedList<String> list = new CursorLinkedList<>();
        assertThatNullPointerException().isThrownBy(() -> list.append(null));
        assertThatNullPointerException().isThrownBy(() -> list.indexOf(null));
        assertThatNullPointerException().isThrownBy(() -> list.remove(null));
    }

    @Test
    void reusesFreedCursorSlotsAndFailsCleanlyWhenCapacityIsExhausted() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        for (int value = 0; value < 99; value++) {
            list.append(value);
        }
        assertThatThrownBy(() -> list.append(99)).isInstanceOf(OutOfMemoryError.class);
        list.removeByIndex(0);
        list.append(99);
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(98)).isEqualTo(99);
    }

    @Test
    void printsEachElementInLogicalOrder() {
        CursorLinkedList<Integer> list = new CursorLinkedList<>();
        list.append(3);
        list.append(6);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            list.printList();
        } finally {
            System.setOut(original);
        }
        assertThat(bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n")).isEqualTo("3\n6\n");
    }

    @Test
    @Tag("suspected-bug")
    void removingAnAbsentValueShouldNotCorruptTheLogicalLength() {
        CursorLinkedList<String> list = new CursorLinkedList<>();
        list.append("kept");
        list.remove("absent");
        assertThat(list.get(0)).as("the original element should remain addressable").isEqualTo("kept");
    }
}
