package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class KthElementFinderTest {
    @Test
    void shouldFindKthLargestAndSmallestIncludingDuplicatesCurrentBehavior() {
        int[] values = {7, -3, 5, 5, 0};

        assertThat(KthElementFinder.findKthLargest(values, 1)).isEqualTo(7);
        assertThat(KthElementFinder.findKthLargest(values, 3)).isEqualTo(5);
        assertThat(KthElementFinder.findKthLargest(values, values.length)).isEqualTo(-3);
        assertThat(KthElementFinder.findKthSmallest(values, 1)).isEqualTo(-3);
        assertThat(KthElementFinder.findKthSmallest(values, 4)).isEqualTo(5);
        assertThat(KthElementFinder.findKthSmallest(values, values.length)).isEqualTo(7);
    }

    /**
     * Javadoc and integer rank semantics require the minimum value to win for the
     * kth-smallest rank in an array containing Integer.MIN_VALUE and Integer.MAX_VALUE.
     */
    @Tag("suspected-bug")
    @Test
    void shouldFindExtremeKthSmallestValues() {
        int[] values = {7, -3, 5, 5, 0, Integer.MIN_VALUE, Integer.MAX_VALUE};

        assertThat(KthElementFinder.findKthSmallest(values, 1)).isEqualTo(Integer.MIN_VALUE);
        assertThat(KthElementFinder.findKthSmallest(values, values.length)).isEqualTo(Integer.MAX_VALUE);
    }

    @Test
    void shouldReturnOnlyElementForRankOne() {
        assertThat(KthElementFinder.findKthLargest(new int[] {-9}, 1)).isEqualTo(-9);
        assertThat(KthElementFinder.findKthSmallest(new int[] {-9}, 1)).isEqualTo(-9);
    }

    @Test
    void shouldExposeCurrentInvalidRankFailures() {
        assertThatThrownBy(() -> KthElementFinder.findKthLargest(new int[] {1}, 0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> KthElementFinder.findKthSmallest(new int[] {1}, 0))
            .isInstanceOf(NullPointerException.class);
    }
}
