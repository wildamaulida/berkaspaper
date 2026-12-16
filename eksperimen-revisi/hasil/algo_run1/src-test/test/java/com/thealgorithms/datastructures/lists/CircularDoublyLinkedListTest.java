package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CircularDoublyLinkedListTest {
    @Test
    void appendsAndRemovesFromBothEndsAndMiddle() {
        CircularDoublyLinkedList<String> list = new CircularDoublyLinkedList<>();

        assertThat(list.toString()).isEqualTo("[]");
        list.append("a");
        list.append("b");
        list.append("c");
        assertThat(list.toString()).isEqualTo("[ a, b, c ]");
        assertThat(list.remove(2)).isEqualTo("c");
        assertThat(list.remove(0)).isEqualTo("a");
        assertThat(list.getSize()).isEqualTo(1);
        assertThat(list.toString()).isEqualTo("[ b ]");
        assertThat(list.remove(0)).isEqualTo("b");
        assertThat(list.toString()).isEqualTo("[]");
    }

    @Test
    void rejectsNullAndInvalidRemovalPositions() {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
        assertThatThrownBy(() -> list.append(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(0)).isInstanceOf(IndexOutOfBoundsException.class);
        list.append(1);
        assertThatThrownBy(() -> list.remove(1)).isInstanceOf(IndexOutOfBoundsException.class);
    }
}
