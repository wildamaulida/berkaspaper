package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class SelfOrganizingLinkedListTest {
    @Test
    void shouldMoveFoundNodeToFront() {
        SelfOrganizingLinkedList<String> list = new SelfOrganizingLinkedList<>();
        list.insert("a");
        list.insert("b");
        list.insert("c");

        assertThat(list.search("c")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("c");
        assertThat(list.getSize()).isEqualTo(3);

        assertThat(list.search("b")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("b");
        assertThat(list.search("missing")).isFalse();
    }

    @Test
    void shouldSupportEmptyNullAndHeadSearch() {
        SelfOrganizingLinkedList<String> list = new SelfOrganizingLinkedList<>();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.getHeadValue()).isNull();
        assertThat(list.search("x")).isFalse();

        list.insert(null);
        assertThat(list.isEmpty()).isFalse();
        assertThat(list.search(null)).isTrue();
        assertThat(list.getHeadValue()).isNull();
    }
}
