package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class MiddleOfLinkedListTest {
    @Test
    void shouldReturnNullForEmptyAndSecondMiddleForEvenLength() {
        assertThat(MiddleOfLinkedList.middleNode(null)).isNull();

        SinglyLinkedListNode one = new SinglyLinkedListNode(1);
        one.next = new SinglyLinkedListNode(2);
        one.next.next = new SinglyLinkedListNode(3);
        one.next.next.next = new SinglyLinkedListNode(4);

        assertThat(MiddleOfLinkedList.middleNode(one).value).isEqualTo(3);
    }

    @Test
    void shouldReturnOnlyMiddleForOddLengthAndDoNotModifyList() {
        SinglyLinkedListNode one = new SinglyLinkedListNode(1);
        one.next = new SinglyLinkedListNode(2);
        one.next.next = new SinglyLinkedListNode(3);

        assertThat(MiddleOfLinkedList.middleNode(one).value).isEqualTo(2);
        assertThat(one.value).isEqualTo(1);
        assertThat(one.next.next.value).isEqualTo(3);
    }
}
