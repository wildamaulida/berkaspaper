package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MiddleOfLinkedListTest {
    @Test
    void returnsNullForEmptyAndSecondMiddleForEvenLength() {
        assertThat(MiddleOfLinkedList.middleNode(null)).isNull();
        SinglyLinkedListNode first = node(1, node(2, node(3, node(4, null))));
        assertThat(MiddleOfLinkedList.middleNode(first).value).isEqualTo(3);
    }

    @Test
    void returnsTheOnlyOrCenterNodeForOddLength() {
        SinglyLinkedListNode only = node(7, null);
        SinglyLinkedListNode three = node(1, node(2, node(3, null)));

        assertThat(MiddleOfLinkedList.middleNode(only)).isSameAs(only);
        assertThat(MiddleOfLinkedList.middleNode(three).value).isEqualTo(2);
    }

    private static SinglyLinkedListNode node(int value, SinglyLinkedListNode next) {
        return new SinglyLinkedListNode(value, next);
    }
}
