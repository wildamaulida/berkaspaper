package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RandomNodeTest {
    @Test
    void aSingleNodeIsTheOnlyPossibleDeterministicSample() {
        RandomNode.ListNode only = new RandomNode.ListNode(42);
        RandomNode sampler = new RandomNode(only);
        assertThat(sampler.getRandom()).isEqualTo(42);
        assertThat(sampler.getRandom()).isEqualTo(42);
    }

    @Test
    void emptyListHasNoSelectableNode() {
        RandomNode sampler = new RandomNode(null);
        assertThatThrownBy(sampler::getRandom).isInstanceOf(IllegalArgumentException.class);
    }
}
