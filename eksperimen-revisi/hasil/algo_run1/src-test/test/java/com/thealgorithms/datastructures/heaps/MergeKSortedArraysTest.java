package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MergeKSortedArraysTest {
    @Test
    void mergesUnevenArraysIncludingEmptyArraysAndDuplicateValues() {
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{1, 4, 8}, {}, {-2, 4}, {0, 3, 10}}))
            .containsExactly(-2, 0, 1, 3, 4, 4, 8, 10);
    }

    @Test
    void returnsAnEmptyResultWhenThereAreNoValues() {
        assertThat(MergeKSortedArrays.mergeKArrays(new int[0][])).isEmpty();
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{}, {}})).isEmpty();
    }

    @Test
    void handlesOneArrayAndIntegerBoundaries() {
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}}))
            .containsExactly(Integer.MIN_VALUE, 0, Integer.MAX_VALUE);
    }
}
