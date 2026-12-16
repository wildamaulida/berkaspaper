package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class KthElementFinderTest {
    @Test
    void findsBoundaryAndInteriorRanksIncludingDuplicatesAndNegativeValues() {
        int[] values = {7, -2, 7, 4, 1};
        assertThat(KthElementFinder.findKthLargest(values, 1)).isEqualTo(7);
        assertThat(KthElementFinder.findKthLargest(values, 3)).isEqualTo(4);
        assertThat(KthElementFinder.findKthLargest(values, values.length)).isEqualTo(-2);
        assertThat(KthElementFinder.findKthSmallest(values, 1)).isEqualTo(-2);
        assertThat(KthElementFinder.findKthSmallest(values, 3)).isEqualTo(4);
        assertThat(KthElementFinder.findKthSmallest(values, values.length)).isEqualTo(7);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsRankLargerThanInputInsteadOfFailingDuringUnboxing() {
        assertThatThrownBy(() -> KthElementFinder.findKthLargest(new int[] {4, 2}, 3)).isInstanceOf(IllegalArgumentException.class);
    }
}
