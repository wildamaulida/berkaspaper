package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ReverseKGroupTest {
    @Test
    void reversesCompleteGroupsAndLeavesIncompleteSuffixInOrder() {
        ReverseKGroup algorithm = new ReverseKGroup();
        SinglyLinkedListNode input = chain(1, 2, 3, 4, 5, 6, 7);
        assertThat(algorithm.length(input)).isEqualTo(7);
        assertChain(algorithm.reverseKGroup(input, 3), 3, 2, 1, 6, 5, 4, 7);
        assertThat(algorithm.length(null)).isZero();
        assertChain(algorithm.reverseKGroup(chain(1, 2), 3), 1, 2);
        assertChain(algorithm.reverseKGroup(chain(1, 2, 3), 1), 1, 2, 3);
    }

    @Test
    @Tag("suspected-bug")
    void zeroGroupSizeShouldLeaveTheInputUnchanged() {
        assertChain(new ReverseKGroup().reverseKGroup(chain(1, 2, 3), 0), 1, 2, 3);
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

    private static void assertChain(SinglyLinkedListNode node, int... values) {
        for (int value : values) {
            assertThat(node).isNotNull();
            assertThat(node.value).isEqualTo(value);
            node = node.next;
        }
        assertThat(node).isNull();
    }
}
