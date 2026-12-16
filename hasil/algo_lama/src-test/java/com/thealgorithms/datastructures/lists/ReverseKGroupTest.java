package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class ReverseKGroupTest {
    @Test
    void shouldReverseCompleteAndPartialGroups() {
        ReverseKGroup algorithm = new ReverseKGroup();
        SinglyLinkedListNode head = chain(1, 2, 3, 4, 5);

        SinglyLinkedListNode reversed = algorithm.reverseKGroup(head, 3);

        assertThat(values(reversed)).containsExactly(3, 2, 1, 4, 5);
        assertThat(algorithm.length(reversed)).isEqualTo(5);
    }

    @Test
    void shouldLeaveListUnchangedForKOneOrLargerThanLength() {
        ReverseKGroup algorithm = new ReverseKGroup();
        SinglyLinkedListNode head = chain(1, 2, 3);
        assertThat(values(algorithm.reverseKGroup(head, 1))).containsExactly(1, 2, 3);
        assertThat(values(algorithm.reverseKGroup(head, 10))).containsExactly(1, 2, 3);
        assertThat(algorithm.reverseKGroup(null, 2)).isNull();
    }

    private SinglyLinkedListNode chain(int... values) {
        SinglyLinkedListNode head = null;
        SinglyLinkedListNode tail = null;
        for (int value : values) {
            SinglyLinkedListNode node = new SinglyLinkedListNode(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    private java.util.List<Integer> values(SinglyLinkedListNode head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        for (SinglyLinkedListNode current = head; current != null; current = current.next) {
            values.add(current.value);
        }
        return values;
    }
}
