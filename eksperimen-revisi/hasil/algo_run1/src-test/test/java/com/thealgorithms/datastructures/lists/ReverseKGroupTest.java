package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReverseKGroupTest {
    private final ReverseKGroup reverse = new ReverseKGroup();

    @Test
    void reversesCompleteGroupsAndLeavesIncompleteTail() {
        SinglyLinkedListNode head = list(1, 2, 3, 4, 5);
        SinglyLinkedListNode result = reverse.reverseKGroup(head, 2);

        assertThat(values(result)).containsExactly(2, 1, 4, 3, 5);
        assertThat(reverse.length(result)).isEqualTo(5);
    }

    @Test
    void handlesNullAndGroupLargerThanList() {
        assertThat(reverse.reverseKGroup(null, 3)).isNull();
        SinglyLinkedListNode head = list(1, 2);
        assertThat(reverse.reverseKGroup(head, 3)).isSameAs(head);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void nonPositiveGroupSizeShouldLeaveListUnchanged() {
        SinglyLinkedListNode head = list(1, 2);

        assertThat(reverse.reverseKGroup(head, 0)).isSameAs(head);
    }

    private static SinglyLinkedListNode list(int... values) {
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

    private static int[] values(SinglyLinkedListNode head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        while (head != null) {
            values.add(head.value);
            head = head.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }
}
