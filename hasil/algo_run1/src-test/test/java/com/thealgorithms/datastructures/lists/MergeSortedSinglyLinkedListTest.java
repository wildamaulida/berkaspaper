package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MergeSortedSinglyLinkedListTest {
    @Test
    void mergesSortedSequencesIncludingDuplicatesAndEmptyList() {
        SinglyLinkedList left = listOf(1, 3, 5);
        SinglyLinkedList right = listOf(1, 2, 6);

        SinglyLinkedList merged = MergeSortedSinglyLinkedList.merge(left, right);
        assertThat(merged.toString()).isEqualTo("1->1->2->3->5->6");
        assertThat(merged.size()).isEqualTo(6);
        assertThat(MergeSortedSinglyLinkedList.merge(new SinglyLinkedList(), listOf(1, 2, 6)).toString())
            .isEqualTo("1->2->6");
        assertThat(MergeSortedSinglyLinkedList.merge(listOf(2, 4), new SinglyLinkedList()).toString())
            .isEqualTo("2->4");
        assertThatThrownBy(() -> MergeSortedSinglyLinkedList.merge(null, right))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void mergeShouldLeaveItsInputListsUnchanged() {
        SinglyLinkedList left = listOf(1, 3);
        SinglyLinkedList right = listOf(2, 4);

        MergeSortedSinglyLinkedList.merge(left, right);

        assertThat(right.toString()).isEqualTo("2->4");
    }

    private static SinglyLinkedList listOf(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
