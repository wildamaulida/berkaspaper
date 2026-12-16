package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MiddleOfLinkedListTest {
    @Test
    void returnsNullForEmptyAndMiddleForOddAndEvenLengths() {
        assertThat(MiddleOfLinkedList.middleNode(null)).isNull();
        SinglyLinkedListNode one = node(1);
        assertThat(MiddleOfLinkedList.middleNode(one)).isSameAs(one);

        SinglyLinkedListNode odd = chain(1, 2, 3, 4, 5);
        assertThat(MiddleOfLinkedList.middleNode(odd).value).isEqualTo(3);
        SinglyLinkedListNode even = chain(1, 2, 3, 4);
        assertThat(MiddleOfLinkedList.middleNode(even).value).isEqualTo(3);
        assertThat(new SinglyLinkedList(odd, 5).toString()).isEqualTo("1->2->3->4->5");
    }

    private static SinglyLinkedListNode node(int value) {
        return new SinglyLinkedListNode(value);
    }

    private static SinglyLinkedListNode chain(int... values) {
        SinglyLinkedListNode head = null;
        SinglyLinkedListNode tail = null;
        for (int value : values) {
            SinglyLinkedListNode current = node(value);
            if (head == null) {
                head = current;
            } else {
                tail.next = current;
            }
            tail = current;
        }
        return head;
    }
}
