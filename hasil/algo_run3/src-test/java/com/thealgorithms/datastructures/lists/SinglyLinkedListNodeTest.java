package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SinglyLinkedListNodeTest {
    @Test
    void constructorsInitializeValuesAndSuccessors() {
        SinglyLinkedListNode empty = new SinglyLinkedListNode();
        assertThat(empty.value).isZero();
        assertThat(empty.next).isNull();

        SinglyLinkedListNode tail = new SinglyLinkedListNode(2);
        SinglyLinkedListNode head = new SinglyLinkedListNode(1, tail);
        assertThat(head.value).isEqualTo(1);
        assertThat(head.next).isSameAs(tail);
        assertThat(tail.value).isEqualTo(2);
        assertThat(tail.next).isNull();
    }
}
