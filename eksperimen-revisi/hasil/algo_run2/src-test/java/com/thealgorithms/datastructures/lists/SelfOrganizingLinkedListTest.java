package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SelfOrganizingLinkedListTest {
    @Test
    void successfulSearchMovesNodeToFrontAndMissingSearchKeepsState() {
        SelfOrganizingLinkedList<String> list = new SelfOrganizingLinkedList<>();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.search("x")).isFalse();
        list.insert("a");
        list.insert("b");
        list.insert("c");
        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.getHeadValue()).isEqualTo("a");

        assertThat(list.search("c")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("c");
        assertThat(list.search("missing")).isFalse();
        assertThat(list.getHeadValue()).isEqualTo("c");
        assertThat(list.search("b")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("b");
        assertThat(list.search("b")).isTrue();
        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.isEmpty()).isFalse();
    }
}
