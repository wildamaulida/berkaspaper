package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CircularDoublyLinkedListTest {
    @Test
    void appendAndRemovalPreserveForwardAndBackwardCircularLinks() {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
        assertThat(list.toString()).isEqualTo("[]");
        assertThat(list.head.next).isSameAs(list.head);
        assertThat(list.head.prev).isSameAs(list.head);

        list.append(4);
        list.append(8);
        list.append(12);
        assertThat(list.toString()).isEqualTo("[ 4, 8, 12 ]");
        assertThat(list.head.next.prev).isSameAs(list.head);
        assertThat(list.head.prev.next).isSameAs(list.head);
        assertThat(list.head.next.next.next.next).isSameAs(list.head);
        assertThat(list.head.prev.prev.prev.prev).isSameAs(list.head);

        assertThat(list.remove(1)).isEqualTo(8);
        assertThat(list.toString()).isEqualTo("[ 4, 12 ]");
        assertThat(list.remove(0)).isEqualTo(4);
        assertThat(list.remove(0)).isEqualTo(12);
        assertThat(list.getSize()).isZero();
        assertThat(list.head.next).isSameAs(list.head);
        assertThat(list.head.prev).isSameAs(list.head);
    }

    @Test
    void rejectsNullAndOutOfRangeRemovalsWithoutMutation() {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
        assertThatNullPointerException().isThrownBy(() -> list.append(null));
        list.append(5);
        assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThat(list.toString()).isEqualTo("[ 5 ]");
    }
}
