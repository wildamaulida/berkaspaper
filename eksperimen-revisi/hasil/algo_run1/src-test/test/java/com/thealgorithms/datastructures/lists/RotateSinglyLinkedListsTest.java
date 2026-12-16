package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RotateSinglyLinkedListsTest {
    private final RotateSinglyLinkedLists rotator = new RotateSinglyLinkedLists();

    @Test
    void rotatesRightAndNormalizesStepsPastLength() {
        assertThat(values(rotator.rotateRight(list(1, 2, 3, 4, 5), 2)))
            .containsExactly(4, 5, 1, 2, 3);
        assertThat(values(rotator.rotateRight(list(1, 2, 3), 4))).containsExactly(3, 1, 2);
    }

    @Test
    void keepsNullSingleAndZeroRotationInputs() {
        assertThat(rotator.rotateRight(null, 4)).isNull();
        SinglyLinkedListNode single = list(9);
        assertThat(rotator.rotateRight(single, 5)).isSameAs(single);
        assertThat(values(rotator.rotateRight(list(1, 2, 3), 0))).containsExactly(1, 2, 3);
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
