package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FlattenMultilevelLinkedListTest {
    @Test
    void flattensSortedChildAndNextChains() {
        FlattenMultilevelLinkedList.Node first = node(5);
        first.child = node(7);
        first.child.child = node(8);
        first.next = node(10);
        first.next.child = node(12);

        FlattenMultilevelLinkedList.Node flattened = FlattenMultilevelLinkedList.flatten(first);
        assertThat(values(flattened)).containsExactly(5, 7, 8, 10, 12);
        assertThat(first.next).isNull();
    }

    @Test
    void handlesNullAndAlreadySingleNode() {
        FlattenMultilevelLinkedList.Node single = node(2);
        assertThat(FlattenMultilevelLinkedList.flatten(null)).isNull();
        assertThat(FlattenMultilevelLinkedList.flatten(single)).isSameAs(single);
    }

    @Test
    void mergesEqualValuesAndNodesWithoutChildChains() {
        FlattenMultilevelLinkedList.Node first = node(1);
        first.child = node(3);
        first.next = node(1);
        first.next.child = node(2);

        assertThat(values(FlattenMultilevelLinkedList.flatten(first))).containsExactly(1, 1, 2, 3);
    }

    private static FlattenMultilevelLinkedList.Node node(int value) {
        return new FlattenMultilevelLinkedList.Node(value);
    }

    private static int[] values(FlattenMultilevelLinkedList.Node head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        while (head != null) {
            values.add(head.data);
            head = head.child;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }
}
