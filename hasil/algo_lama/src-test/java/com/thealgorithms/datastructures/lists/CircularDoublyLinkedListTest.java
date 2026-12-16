package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class CircularDoublyLinkedListTest {
    @Test
    void shouldAppendRemoveAndTraverseInInsertionOrder() {
        CircularDoublyLinkedList<String> list = new CircularDoublyLinkedList<>();

        list.append("a");
        list.append("b");
        list.append("c");

        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.toString()).isEqualTo("[ a, b, c ]");
        assertThat(list.remove(1)).isEqualTo("b");
        assertThat(list.getSize()).isEqualTo(2);
        assertThat(list.remove(1)).isEqualTo("c");
        assertThat(list.remove(0)).isEqualTo("a");
        assertThat(list.toString()).isEqualTo("[]");
    }

    @Test
    void shouldRejectNullAndOutOfRangeRemoval() {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();

        assertThatThrownBy(() -> list.append(null))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(-1))
            .isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(0))
            .isInstanceOf(IndexOutOfBoundsException.class);
    }
}
