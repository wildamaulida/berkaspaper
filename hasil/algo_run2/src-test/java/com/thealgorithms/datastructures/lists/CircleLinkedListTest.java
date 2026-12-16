package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CircleLinkedListTest {
    @Test
    void appendsAndRemovesHeadMiddleAndTailWhileKeepingTheRingConsistent() {
        CircleLinkedList<Integer> list = new CircleLinkedList<>();
        assertThat(list.toString()).isEqualTo("[]");
        assertThat(list.getSize()).isZero();

        list.append(10);
        list.append(20);
        list.append(30);
        assertThat(list.toString()).isEqualTo("[ 10, 20, 30 ]");
        assertThat(list.getSize()).isEqualTo(3);

        assertThat(list.remove(1)).isEqualTo(20);
        assertThat(list.toString()).isEqualTo("[ 10, 30 ]");
        assertThat(list.remove(0)).isEqualTo(10);
        assertThat(list.remove(0)).isEqualTo(30);
        assertThat(list.toString()).isEqualTo("[]");
        assertThat(list.getSize()).isZero();
    }

    @Test
    void rejectsNullAndInvalidPositionsWithoutChangingContents() {
        CircleLinkedList<Integer> list = new CircleLinkedList<>();
        assertThatNullPointerException().isThrownBy(() -> list.append(null));
        list.append(7);
        assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.remove(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThat(list.toString()).isEqualTo("[ 7 ]");
        assertThat(list.getSize()).isEqualTo(1);
    }
}
