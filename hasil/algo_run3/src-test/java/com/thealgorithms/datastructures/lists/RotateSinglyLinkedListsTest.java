package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class RotateSinglyLinkedListsTest {
    private final RotateSinglyLinkedLists rotator = new RotateSinglyLinkedLists();

    @Test
    void rotatesRightAndNormalizesLargeStepCounts() {
        assertThat(values(rotator.rotateRight(chain(1, 2, 3, 4, 5), 2))).containsExactly(4, 5, 1, 2, 3);
        assertThat(values(rotator.rotateRight(chain(1, 2, 3), 8))).containsExactly(2, 3, 1);
        assertThat(values(rotator.rotateRight(chain(1, 2, 3), 3))).containsExactly(1, 2, 3);
    }

    @Test
    void preservesEmptySingletonAndZeroStepInputs() {
        assertThat(rotator.rotateRight(null, 4)).isNull();
        SinglyLinkedListNode one = new SinglyLinkedListNode(1);
        assertThat(rotator.rotateRight(one, 9)).isSameAs(one);
        SinglyLinkedListNode head = chain(1, 2);
        assertThat(rotator.rotateRight(head, 0)).isSameAs(head);
        assertThat(values(head)).containsExactly(1, 2);
    }

    private static SinglyLinkedListNode chain(int... values) {
        SinglyLinkedListNode head = null;
        SinglyLinkedListNode tail = null;
        for (int value : values) {
            SinglyLinkedListNode current = new SinglyLinkedListNode(value);
            if (head == null) {
                head = current;
            } else {
                tail.next = current;
            }
            tail = current;
        }
        return head;
    }

    private static List<Integer> values(SinglyLinkedListNode node) {
        List<Integer> result = new ArrayList<>();
        while (node != null) {
            result.add(node.value);
            node = node.next;
        }
        return result;
    }
}
