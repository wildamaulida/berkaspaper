package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MergeKSortedLinkedListTest {
    private final MergeKSortedLinkedList merger = new MergeKSortedLinkedList();

    @Test
    void mergesSortedListsIncludingDuplicatesAndNullHeads() {
        MergeKSortedLinkedList.Node[] lists = {
            chain(1, 4, 5),
            null,
            chain(1, 3, 4),
            chain(2, 6)
        };
        assertThat(values(merger.mergeKList(lists, lists.length))).containsExactly(1, 1, 2, 3, 4, 4, 5, 6);
    }

    @Test
    void handlesNullEmptyAndAllNullInputs() {
        assertThat(merger.mergeKList(null, 0)).isNull();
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

    private static List<Integer> values(MergeKSortedLinkedList.Node head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.data);
            head = head.next;
        }
        return result;
    }
}
