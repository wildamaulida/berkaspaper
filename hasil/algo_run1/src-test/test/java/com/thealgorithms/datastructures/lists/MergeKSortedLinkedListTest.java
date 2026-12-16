package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MergeKSortedLinkedListTest {
    private final MergeKSortedLinkedList merger = new MergeKSortedLinkedList();

    @Test
    void mergesListsWithDuplicatesAndEmptyInputs() {
        MergeKSortedLinkedList.Node[] lists = {
            node(1, node(4, node(4, null))),
            null,
            node(2, node(3, null)),
        };

        assertThat(values(merger.mergeKList(lists, lists.length))).containsExactly(1, 2, 3, 4, 4);
        assertThat(merger.mergeKList(null, 2)).isNull();
        assertThat(merger.mergeKList(lists, 0)).isNull();
        assertThat(merger.mergeKList(new MergeKSortedLinkedList.Node[] {null, null}, 2)).isNull();
        assertThat(values(merger.mergeKList(new MergeKSortedLinkedList.Node[] {new MergeKSortedLinkedList.Node(9)}, 1)))
            .containsExactly(9);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void shouldHonorTheNumberOfListsArgument() {
        MergeKSortedLinkedList.Node[] lists = {node(1, null), node(2, null)};

        assertThat(values(merger.mergeKList(lists, 1))).containsExactly(1);
    }

    private static MergeKSortedLinkedList.Node node(int value, MergeKSortedLinkedList.Node next) {
        return new MergeKSortedLinkedList.Node(value, next);
    }

    private static int[] values(MergeKSortedLinkedList.Node head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        while (head != null) {
            values.add(head.data);
            head = head.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }
}
