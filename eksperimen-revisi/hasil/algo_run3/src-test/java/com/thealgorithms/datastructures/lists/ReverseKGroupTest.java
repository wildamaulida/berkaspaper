package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReverseKGroupTest {
    private final ReverseKGroup reverser = new ReverseKGroup();

    @Test
    void reversesCompleteGroupsAndLeavesTheRemainderInOrder() {
        SinglyLinkedListNode head = chain(1, 2, 3, 4, 5, 6, 7);
        assertThat(reverser.length(head)).isEqualTo(7);
        assertThat(values(reverser.reverseKGroup(head, 3))).containsExactly(3, 2, 1, 6, 5, 4, 7);
    }

    @Test
    void leavesListsShorterThanTheGroupUnchanged() {
        assertThat(reverser.length(null)).isZero();
        assertThat(reverser.reverseKGroup(null, 2)).isNull();
        assertThat(values(reverser.reverseKGroup(chain(1, 2), 3))).containsExactly(1, 2);
        assertThat(values(reverser.reverseKGroup(chain(9), 1))).containsExactly(9);
    }

    private static SinglyLinkedListNode chain(int... values) {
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

    private static java.util.List<Integer> values(SinglyLinkedListNode node) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        while (node != null) {
            values.add(node.value);
            node = node.next;
        }
        return values;
    }
}
