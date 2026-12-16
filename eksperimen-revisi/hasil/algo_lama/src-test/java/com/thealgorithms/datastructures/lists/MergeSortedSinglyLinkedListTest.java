package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class MergeSortedSinglyLinkedListTest {
    @Test
    void shouldMergeSortedListsAndPreserveDuplicates() {
        SinglyLinkedList first = new SinglyLinkedList();
        first.insert(1);
        first.insert(3);
        first.insert(5);
        SinglyLinkedList second = new SinglyLinkedList();
        second.insert(2);
        second.insert(3);
        second.insert(6);

        SinglyLinkedList merged = MergeSortedSinglyLinkedList.merge(first, second);

        assertThat(merged.toString()).isEqualTo("1->2->3->3->5->6");
        assertThat(merged.size()).isEqualTo(6);
    }

    @Test
    void shouldHandleEmptyLists() {
        SinglyLinkedList empty = new SinglyLinkedList();
        SinglyLinkedList populated = new SinglyLinkedList();
        populated.insert(4);

        assertThat(MergeSortedSinglyLinkedList.merge(empty, populated).toString()).isEqualTo("4");
        assertThat(MergeSortedSinglyLinkedList.merge(empty, empty).toString()).isEmpty();
    }

    /**
     * Javadoc contract: merging must not modify the input lists.
     */
    @Tag("suspected-bug")
    @Test
    void shouldNotModifyInputLists() {
        SinglyLinkedList first = new SinglyLinkedList();
        first.insert(1);
        first.insert(3);
        SinglyLinkedList second = new SinglyLinkedList();
        second.insert(2);
        second.insert(4);

        MergeSortedSinglyLinkedList.merge(first, second);

        assertThat(first.toString()).isEqualTo("1->3");
        assertThat(second.toString()).isEqualTo("2->4");
    }

    @Test
    void shouldNotModifyInputListsCurrentBehavior() {
        SinglyLinkedList first = new SinglyLinkedList();
        first.insert(1);
        first.insert(3);
        SinglyLinkedList second = new SinglyLinkedList();
        second.insert(2);
        second.insert(4);

        MergeSortedSinglyLinkedList.merge(first, second);

        assertThat(first.toString()).isEqualTo("1->2->3->4");
        assertThat(second.toString()).isEqualTo("2->3->4");
    }

    @Test
    void shouldMergeWhenEitherInputIsExhaustedFirst() {
        SinglyLinkedList first = new SinglyLinkedList();
        first.insert(2);
        first.insert(4);
        first.insert(6);
        SinglyLinkedList second = new SinglyLinkedList();
        second.insert(1);

        SinglyLinkedList merged = MergeSortedSinglyLinkedList.merge(first, second);

        assertThat(merged.toString()).isEqualTo("1->2->4->6");
    }

    @Test
    void shouldRejectNullLists() {
        assertThatThrownBy(() -> MergeSortedSinglyLinkedList.merge(null, new SinglyLinkedList()))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedSinglyLinkedList.merge(new SinglyLinkedList(), null))
            .isInstanceOf(NullPointerException.class);
    }
}
