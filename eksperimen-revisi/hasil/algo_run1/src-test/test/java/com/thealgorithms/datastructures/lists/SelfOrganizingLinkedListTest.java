package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SelfOrganizingLinkedListTest {
    @Test
    void movesSuccessfulSearchesToTheFrontAndPreservesSize() {
        SelfOrganizingLinkedList<String> list = new SelfOrganizingLinkedList<>();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.getHeadValue()).isNull();
        assertThat(list.search("absent")).isFalse();
        list.insert("a");
        list.insert("b");
        list.insert("c");

        assertThat(list.search("b")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("b");
        assertThat(list.search("b")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("b");
        assertThat(list.search("missing")).isFalse();
        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.isEmpty()).isFalse();
    }
}
