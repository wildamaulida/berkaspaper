package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FlattenMultilevelLinkedListTest {
    @Test
    void flattensSortedChildChainsAndClearsTopLevelLinks() {
        FlattenMultilevelLinkedList.Node first = new FlattenMultilevelLinkedList.Node(5);
        first.child = new FlattenMultilevelLinkedList.Node(7);
        first.child.child = new FlattenMultilevelLinkedList.Node(8);
        first.next = new FlattenMultilevelLinkedList.Node(10);
        first.next.child = new FlattenMultilevelLinkedList.Node(12);
        first.next.child.child = new FlattenMultilevelLinkedList.Node(15);

        FlattenMultilevelLinkedList.Node flattened = FlattenMultilevelLinkedList.flatten(first);
        int[] expected = {5, 7, 8, 10, 12, 15};
        for (int value : expected) {
            assertThat(flattened).isNotNull();
            assertThat(flattened.data).isEqualTo(value);
            assertThat(flattened.next).isNull();
            flattened = flattened.child;
        }
        assertThat(flattened).isNull();
    }

    @Test
    void returnsNullAndSingleNodeUnchanged() {
        assertThat(FlattenMultilevelLinkedList.flatten(null)).isNull();
        FlattenMultilevelLinkedList.Node only = new FlattenMultilevelLinkedList.Node(3);
        assertThat(FlattenMultilevelLinkedList.flatten(only)).isSameAs(only);
    }

    @Test
    void mergesEqualValuesFromAdjacentChildLists() {
        FlattenMultilevelLinkedList.Node first = new FlattenMultilevelLinkedList.Node(2);
        first.child = new FlattenMultilevelLinkedList.Node(4);
        first.next = new FlattenMultilevelLinkedList.Node(2);
        first.next.child = new FlattenMultilevelLinkedList.Node(3);
        first.next.child.child = new FlattenMultilevelLinkedList.Node(4);
        assertChain(FlattenMultilevelLinkedList.flatten(first), 2, 2, 3, 4, 4);
    }

    private static void assertChain(FlattenMultilevelLinkedList.Node node, int... expected) {
        for (int value : expected) {
            assertThat(node).isNotNull();
            assertThat(node.data).isEqualTo(value);
            assertThat(node.next).isNull();
            node = node.child;
        }
        assertThat(node).isNull();
    }
}
