package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MergeKSortedArraysTest {
    @Test
    void mergesArraysWithEmptyInputsDuplicatesAndNegativeValues() {
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{1, 4, 9}, {}, {-3, 4, 8}, {0}})).containsExactly(-3, 0, 1, 4, 4, 8, 9);
        assertThat(MergeKSortedArrays.mergeKArrays(new int[0][])).isEmpty();
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{}, {}})).isEmpty();
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{Integer.MIN_VALUE}, {Integer.MAX_VALUE}})).containsExactly(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Test
    void rejectsNullOuterArrayAndNullSubarrays() {
        assertThatThrownBy(() -> MergeKSortedArrays.mergeKArrays(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeKSortedArrays.mergeKArrays(new int[][] {null})).isInstanceOf(NullPointerException.class);
    }
}
