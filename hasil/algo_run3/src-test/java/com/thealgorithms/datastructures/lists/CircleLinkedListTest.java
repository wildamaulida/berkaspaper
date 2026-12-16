package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CircleLinkedListTest {
    @Test
    void appendsAndRemovesElementsAtEachPosition() {
        CircleLinkedList<Integer> list = new CircleLinkedList<>();
        assertThat(list.getSize()).isZero();
        assertThat(list.toString()).isEqualTo("[]");

        list.append(1);
        list.append(2);
        list.append(3);
        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.toString()).isEqualTo("[ 1, 2, 3 ]");

        assertThat(list.remove(1)).isEqualTo(2);
        assertThat(list.remove(0)).isEqualTo(1);
        assertThat(list.toString()).isEqualTo("[ 3 ]");
        assertThat(list.remove(0)).isEqualTo(3);
        assertThat(list.getSize()).isZero();
        assertThat(list.toString()).isEqualTo("[]");
    }

    @Test
    void rejectsNullAndInvalidPositionsWithoutChangingState() {
        CircleLinkedList<Integer> list = new CircleLinkedList<>();
        assertThatThrownBy(() -> list.append(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(0)).isInstanceOf(IndexOutOfBoundsException.class);
        list.append(7);
        assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThat(list.getSize()).isEqualTo(1);
        assertThat(list.toString()).isEqualTo("[ 7 ]");
    }
}
