package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SortedLinkedListTest {
    @Test
    void insertsInOrderAndDeletesFirstMatchingElementAndTail() {
        SortedLinkedList list = new SortedLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.toString()).isEqualTo("[]");
        assertThat(list.delete(2)).isFalse();
        list.insert(10);
        list.insert(4);
        list.insert(7);
        list.insert(7);
        list.insert(14);
        assertThat(list.toString()).isEqualTo("[4, 7, 7, 10, 14]");
        assertThat(list.search(7)).isTrue();
        assertThat(list.search(8)).isFalse();

        assertThat(list.delete(7)).isTrue();
        assertThat(list.toString()).isEqualTo("[4, 7, 10, 14]");
        assertThat(list.delete(8)).isFalse();
        assertThat(list.delete(14)).isTrue();
        list.insert(15);
        assertThat(list.toString()).isEqualTo("[4, 7, 10, 15]");
        assertThat(list.delete(4)).isTrue();
        assertThat(list.delete(7)).isTrue();
        assertThat(list.delete(10)).isTrue();
        assertThat(list.delete(15)).isTrue();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.toString()).isEqualTo("[]");
    }
}
