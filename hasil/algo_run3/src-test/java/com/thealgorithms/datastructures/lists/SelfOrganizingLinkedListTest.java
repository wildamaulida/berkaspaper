package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SelfOrganizingLinkedListTest {
    @Test
    void movesSuccessfulSearchesToTheFrontAndPreservesSize() {
        SelfOrganizingLinkedList<String> list = new SelfOrganizingLinkedList<>();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.search("missing")).isFalse();
        list.insert("a");
        list.insert("b");
        list.insert("c");
        assertThat(list.getSize()).isEqualTo(3);
        assertThat(list.isEmpty()).isFalse();
        assertThat(list.getHeadValue()).isEqualTo("a");

        assertThat(list.search("c")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("c");
        assertThat(list.search("c")).isTrue();
        assertThat(list.getHeadValue()).isEqualTo("c");
        assertThat(list.search("missing")).isFalse();
        assertThat(list.getHeadValue()).isEqualTo("c");
        assertThat(list.getSize()).isEqualTo(3);
    }

    @Test
    void supportsNullValuesUsingObjectEquality() {
        SelfOrganizingLinkedList<String> list = new SelfOrganizingLinkedList<>();
        assertThat(list.getHeadValue()).isNull();
        list.insert(null);
        list.insert("x");
        assertThat(list.search(null)).isTrue();
        assertThat(list.getHeadValue()).isNull();
        assertThat(list.getSize()).isEqualTo(2);
    }
}
