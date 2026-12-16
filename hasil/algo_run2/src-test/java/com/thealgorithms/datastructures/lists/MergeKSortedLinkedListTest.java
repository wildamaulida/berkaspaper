package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MergeKSortedLinkedListTest {
    @Test
    void mergesSeveralSortedChainsIncludingDuplicatesAndNullHeads() {
        MergeKSortedLinkedList.Node[] lists = {
            chain(1, 4, 7),
            null,
            chain(1, 3, 8),
            chain(2, 6)
        };
        MergeKSortedLinkedList.Node merged = new MergeKSortedLinkedList().mergeKList(lists, lists.length);
        assertChain(merged, 1, 1, 2, 3, 4, 6, 7, 8);
    }

    @Test
    void handlesNullArrayZeroListsAndAllEmptyLists() {
        MergeKSortedLinkedList merger = new MergeKSortedLinkedList();
        assertThat(merger.mergeKList(null, 2)).isNull();
        assertThat(merger.mergeKList(new MergeKSortedLinkedList.Node[0], 0)).isNull();
        assertThat(merger.mergeKList(new MergeKSortedLinkedList.Node[] {null, null}, 2)).isNull();
    }

    private static MergeKSortedLinkedList.Node chain(int... values) {
        MergeKSortedLinkedList.Node head = null;
        MergeKSortedLinkedList.Node tail = null;
        for (int value : values) {
            MergeKSortedLinkedList.Node node = new MergeKSortedLinkedList.Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    private static void assertChain(MergeKSortedLinkedList.Node node, int... expected) {
        for (int value : expected) {
            assertThat(node).isNotNull();
            assertThat(node.data).isEqualTo(value);
            node = node.next;
        }
        assertThat(node).isNull();
    }
}
