package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RandomNodeTest {
    @Test
    void returnsTheOnlyValueFromASingleNodeList() {
        assertThat(new RandomNode(new RandomNode.ListNode(17)).getRandom()).isEqualTo(17);
    }

    @Test
    void emptyListHasNoSelectableRandomValue() {
        RandomNode empty = new RandomNode(null);
        assertThatThrownBy(empty::getRandom).isInstanceOf(IllegalArgumentException.class);
    }
}
