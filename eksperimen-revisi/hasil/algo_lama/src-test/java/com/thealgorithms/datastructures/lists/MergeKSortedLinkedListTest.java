package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class MergeKSortedLinkedListTest {
    @Test
    void shouldMergeKSortedLists() {
        MergeKSortedLinkedList.Node first =
            new MergeKSortedLinkedList.Node(1, new MergeKSortedLinkedList.Node(4));
        MergeKSortedLinkedList.Node second =
            new MergeKSortedLinkedList.Node(2, new MergeKSortedLinkedList.Node(6));
        MergeKSortedLinkedList.Node third =
            new MergeKSortedLinkedList.Node(3, new MergeKSortedLinkedList.Node(5));

        MergeKSortedLinkedList merger = new MergeKSortedLinkedList();
        MergeKSortedLinkedList.Node head =
            merger.mergeKList(new MergeKSortedLinkedList.Node[] {first, second, third}, 3);

        assertThat(values(head)).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void shouldHandleEmptyArrayNullHeadsAndKZero() {
        MergeKSortedLinkedList merger = new MergeKSortedLinkedList();
        assertThat(merger.mergeKList(null, 0)).isNull();
        assertThat(merger.mergeKList(new MergeKSortedLinkedList.Node[0], 0)).isNull();
        assertThat(merger.mergeKList(
            new MergeKSortedLinkedList.Node[] {null, null}, 2)).isNull();
    }

    private java.util.List<Integer> values(MergeKSortedLinkedList.Node head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        for (MergeKSortedLinkedList.Node current = head; current != null; current = current.next) {
            values.add(current.data);
        }
        return values;
    }
}
