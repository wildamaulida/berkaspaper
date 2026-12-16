package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class RotateSinglyLinkedListsTest {
    @Test
    void shouldRotateRightForNormalAndOversizedK() {
        RotateSinglyLinkedLists algorithm = new RotateSinglyLinkedLists();
        SinglyLinkedListNode head = chain(1, 2, 3, 4, 5);

        assertThat(values(algorithm.rotateRight(head, 2))).containsExactly(4, 5, 1, 2, 3);
        assertThat(values(algorithm.rotateRight(chain(1, 2, 3, 4, 5), 7)))
            .containsExactly(4, 5, 1, 2, 3);
    }

    @Test
    void shouldHandleNullZeroAndMultipleOfLength() {
        RotateSinglyLinkedLists algorithm = new RotateSinglyLinkedLists();
        assertThat(algorithm.rotateRight(null, 3)).isNull();
        SinglyLinkedListNode head = chain(1, 2, 3);
        assertThat(values(algorithm.rotateRight(head, 0))).containsExactly(1, 2, 3);
        assertThat(values(algorithm.rotateRight(chain(1, 2, 3), 3)))
            .containsExactly(1, 2, 3);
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
