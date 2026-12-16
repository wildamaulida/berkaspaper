package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class FlattenMultilevelLinkedListTest {
    @Test
    void flattensSeveralSortedChildListsAndClearsNextLinks() {
        FlattenMultilevelLinkedList.Node first = node(5);
        first.child = chain(7, 8, 30);
        first.next = node(10);
        first.next.child = chain(20);
        first.next.next = node(19);
        first.next.next.child = chain(22, 50);
        first.next.next.next = node(28);
        first.next.next.next.child = chain(35, 40, 45);

        FlattenMultilevelLinkedList.Node flattened = FlattenMultilevelLinkedList.flatten(first);
        assertThat(values(flattened)).containsExactly(5, 7, 8, 10, 19, 20, 22, 28, 30, 35, 40, 45, 50);
        for (FlattenMultilevelLinkedList.Node current = flattened; current != null; current = current.child) {
            assertThat(current.next).isNull();
        }
    }

    @Test
    void returnsNullAndSingleNodesUnchanged() {
        assertThat(FlattenMultilevelLinkedList.flatten(null)).isNull();
        FlattenMultilevelLinkedList.Node single = node(9);
        assertThat(FlattenMultilevelLinkedList.flatten(single)).isSameAs(single);
    }

    private static FlattenMultilevelLinkedList.Node node(int value) {
        return new FlattenMultilevelLinkedList.Node(value);
    }

    private static FlattenMultilevelLinkedList.Node chain(int... values) {
        FlattenMultilevelLinkedList.Node head = null;
        FlattenMultilevelLinkedList.Node tail = null;
        for (int value : values) {
            FlattenMultilevelLinkedList.Node current = node(value);
            if (head == null) {
                head = current;
            } else {
                tail.child = current;
            }
            tail = current;
        }
        return head;
    }

    private static List<Integer> values(FlattenMultilevelLinkedList.Node head) {
        List<Integer> result = new ArrayList<>();
        for (FlattenMultilevelLinkedList.Node current = head; current != null; current = current.child) {
            result.add(current.data);
        }
        return result;
    }
}
