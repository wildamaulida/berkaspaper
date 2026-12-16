package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class FlattenMultilevelLinkedListTest {
    @Test
    void shouldFlattenEmptyAndSingleLevelLists() {
        assertThat(FlattenMultilevelLinkedList.flatten(null)).isNull();
        FlattenMultilevelLinkedList.Node single = new FlattenMultilevelLinkedList.Node(7);
        assertThat(FlattenMultilevelLinkedList.flatten(single)).isSameAs(single);
    }

    @Test
    void shouldFlattenAndSortMultilevelLists() {
        FlattenMultilevelLinkedList.Node top = new FlattenMultilevelLinkedList.Node(5);
        top.child = new FlattenMultilevelLinkedList.Node(7);
        top.child.child = new FlattenMultilevelLinkedList.Node(8);
        top.next = new FlattenMultilevelLinkedList.Node(10);
        top.next.child = new FlattenMultilevelLinkedList.Node(20);

        FlattenMultilevelLinkedList.Node result = FlattenMultilevelLinkedList.flatten(top);

        assertThat(result.data).isEqualTo(5);
        assertThat(result.child.data).isEqualTo(7);
        assertThat(result.child.child.data).isEqualTo(8);
        assertThat(result.child.child.child.data).isEqualTo(10);
        assertThat(result.child.child.child.child.data).isEqualTo(20);
        assertThat(result.child.child.child.child.child).isNull();
        assertThat(result.next).isNull();
    }

    @Test
    void shouldFlattenEqualValuesAndChooseTheRightListFirstOnTies() {
        FlattenMultilevelLinkedList.Node first = new FlattenMultilevelLinkedList.Node(2);
        first.child = new FlattenMultilevelLinkedList.Node(4);
        first.next = new FlattenMultilevelLinkedList.Node(2);
        first.next.child = new FlattenMultilevelLinkedList.Node(3);

        FlattenMultilevelLinkedList.Node result = FlattenMultilevelLinkedList.flatten(first);

        assertThat(result.data).isEqualTo(2);
        assertThat(result.child.data).isEqualTo(2);
        assertThat(result.child.child.data).isEqualTo(3);
        assertThat(result.child.child.child.data).isEqualTo(4);
    }
}
