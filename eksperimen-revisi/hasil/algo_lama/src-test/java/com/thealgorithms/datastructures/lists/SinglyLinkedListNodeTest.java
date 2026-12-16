package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class SinglyLinkedListNodeTest {
    @Test
    void shouldCreateNodeWithDefaultsAndExplicitNext() {
        SinglyLinkedListNode empty = new SinglyLinkedListNode();
        assertThat(empty.value).isZero();
        assertThat(empty.next).isNull();

        SinglyLinkedListNode tail = new SinglyLinkedListNode(2);
        SinglyLinkedListNode head = new SinglyLinkedListNode(1, tail);
        assertThat(head.value).isEqualTo(1);
        assertThat(head.next).isSameAs(tail);
        assertThat(tail.next).isNull();
    }
}
