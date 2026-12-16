package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RotateSinglyLinkedListsTest {
    @Test
    void rotatesRightAndHandlesZeroMultiplesAndShortLists() {
        RotateSinglyLinkedLists rotation = new RotateSinglyLinkedLists();
        assertChain(rotation.rotateRight(chain(1, 2, 3, 4, 5), 2), 4, 5, 1, 2, 3);
        assertChain(rotation.rotateRight(chain(1, 2, 3), 3), 1, 2, 3);
        assertChain(rotation.rotateRight(chain(1, 2, 3), 0), 1, 2, 3);
        assertChain(rotation.rotateRight(chain(8), 11), 8);
        assertThat(rotation.rotateRight(null, 4)).isNull();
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

    private static void assertChain(SinglyLinkedListNode node, int... expected) {
        for (int value : expected) {
            assertThat(node).isNotNull();
            assertThat(node.value).isEqualTo(value);
            node = node.next;
        }
        assertThat(node).isNull();
    }
}
