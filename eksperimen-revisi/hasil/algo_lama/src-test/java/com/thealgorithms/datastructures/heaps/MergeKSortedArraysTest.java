package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class MergeKSortedArraysTest {
    @Test
    void shouldMergeSortedArraysWithEmptyArraysAndDuplicates() {
        int[] actual = MergeKSortedArrays.mergeKArrays(new int[][] {{-4, 2, 2}, {}, {-4, 0}, {1, 9}});

        assertThat(actual).containsExactly(-4, -4, 0, 1, 2, 2, 9);
    }

    @Test
    void shouldReturnEmptyResultForNoArraysOrOnlyEmptyArrays() {
        assertThat(MergeKSortedArrays.mergeKArrays(new int[0][])).isEmpty();
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{}, {}, {}})).isEmpty();
    }

    @Test
    void shouldMergeSingleArrayWithoutChangingItsValues() {
        int[] input = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};

        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {input})).containsExactly(input);
    }

    @Test
    void shouldRejectNullOuterOrInnerArrayAccordingToCurrentContract() {
        assertThatThrownBy(() -> MergeKSortedArrays.mergeKArrays(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeKSortedArrays.mergeKArrays(new int[][] {null})).isInstanceOf(NullPointerException.class);
    }
}
