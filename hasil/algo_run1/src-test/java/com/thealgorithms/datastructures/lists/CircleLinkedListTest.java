package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CircleLinkedListTest {
    @Test
    void appendsAndRemovesElementsInPositionOrder() {
        CircleLinkedList<Integer> list = new CircleLinkedList<>();

        assertThat(list.toString()).isEqualTo("[]");
        list.append(10);
        list.append(20);
        list.append(30);

        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.toString()).isEqualTo("[ 10, 20, 30 ]");
        assertThat(list.remove(1)).isEqualTo(20);
        assertThat(list.remove(0)).isEqualTo(10);
        assertThat(list.toString()).isEqualTo("[ 30 ]");
        assertThat(list.remove(0)).isEqualTo(30);
        assertThat(list.getSize()).isZero();
        assertThat(list.toString()).isEqualTo("[]");
    }

    @Test
    void rejectsNullAndInvalidRemovalPositions() {
        CircleLinkedList<Integer> list = new CircleLinkedList<>();

        assertThatThrownBy(() -> list.append(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(0)).isInstanceOf(IndexOutOfBoundsException.class);
        list.append(1);
        assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(1)).isInstanceOf(IndexOutOfBoundsException.class);
    }
}
