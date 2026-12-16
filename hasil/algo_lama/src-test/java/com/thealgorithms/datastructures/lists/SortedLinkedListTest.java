package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class SortedLinkedListTest {
    @Test
    void shouldMaintainSortedOrderAcrossInsertSearchAndDelete() {
        SortedLinkedList list = new SortedLinkedList();
        assertThat(list.isEmpty()).isTrue();
        list.insert(20);
        list.insert(5);
        list.insert(10);
        list.insert(10);
        assertThat(list.toString()).isEqualTo("[5, 10, 10, 20]");
        assertThat(list.search(10)).isTrue();
        assertThat(list.search(7)).isFalse();

        assertThat(list.delete(10)).isTrue();
        assertThat(list.delete(10)).isTrue();
        assertThat(list.delete(10)).isFalse();
        assertThat(list.toString()).isEqualTo("[5, 20]");
        assertThat(list.isEmpty()).isFalse();
    }

    @Test
    void shouldSupportEmptyDeleteAndHeadTailDeletion() {
        SortedLinkedList list = new SortedLinkedList();
        assertThat(list.delete(-1)).isFalse();
        list.insert(-5);
        list.insert(0);
        list.insert(5);
        assertThat(list.delete(-5)).isTrue();
        assertThat(list.delete(5)).isTrue();
        assertThat(list.toString()).isEqualTo("[0]");
        assertThat(list.delete(0)).isTrue();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.toString()).isEqualTo("[]");
    }

    @Test
    void shouldWalkMultipleNodesWhenInsertingWithinTheList() {
        SortedLinkedList list = new SortedLinkedList();
        list.insert(5);
        list.insert(10);
        list.insert(20);

        list.insert(15);

        assertThat(list.toString()).isEqualTo("[5, 10, 15, 20]");
        assertThat(list.search(20)).isTrue();
    }

    @Test
    void shouldHandleDuplicateValuesInASingleNodeList() {
        SortedLinkedList list = new SortedLinkedList();
        list.insert(4);
        list.insert(4);

        assertThat(list.toString()).isEqualTo("[4, 4]");
        assertThat(list.delete(4)).isTrue();
        assertThat(list.delete(4)).isTrue();
        assertThat(list.isEmpty()).isTrue();
    }
}
