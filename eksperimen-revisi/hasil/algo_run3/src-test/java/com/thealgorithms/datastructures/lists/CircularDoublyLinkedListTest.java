package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CircularDoublyLinkedListTest {
    @Test
    void appendsAndUnlinksHeadMiddleAndTail() {
        CircularDoublyLinkedList<String> list = new CircularDoublyLinkedList<>();
        assertThat(list.getSize()).isZero();
        assertThat(list.toString()).isEqualTo("[]");

        list.append("a");
        list.append("b");
        list.append("c");
        assertThat(list.toString()).isEqualTo("[ a, b, c ]");
        assertThat(list.remove(1)).isEqualTo("b");
        assertThat(list.remove(0)).isEqualTo("a");
        assertThat(list.remove(0)).isEqualTo("c");
        assertThat(list.getSize()).isZero();
        assertThat(list.toString()).isEqualTo("[]");

        list.append("again");
        assertThat(list.remove(0)).isEqualTo("again");
        assertThat(list.getSize()).isZero();
    }

    @Test
    void rejectsNullAndOutOfRangeRemovals() {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
        assertThatThrownBy(() -> list.append(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(0)).isInstanceOf(IndexOutOfBoundsException.class);
        list.append(4);
        assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThat(list.toString()).isEqualTo("[ 4 ]");
        assertThat(list.getSize()).isEqualTo(1);
    }
}
