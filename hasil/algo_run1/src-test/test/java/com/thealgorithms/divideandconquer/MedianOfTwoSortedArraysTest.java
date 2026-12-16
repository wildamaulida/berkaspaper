package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MedianOfTwoSortedArraysTest {

    @Test
    void shouldFindMedianForOddAndEvenCombinedLengths() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 3}, new int[] {2})).isEqualTo(2.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4})).isEqualTo(2.5);
    }

    @Test
    void shouldHandleEmptyInputAndReversedArrayLengths() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[0], new int[] {2, 4, 8})).isEqualTo(4.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {2, 4, 8}, new int[] {1})).isEqualTo(3.0);
    }

    @Test
    void shouldHandleDuplicatesAndNegativeValues() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {-5, -1}, new int[] {-1, 4})).isEqualTo(-1.0);
    }

    @Test
    @Tag("suspected-bug")
    void shouldRejectInputsThatCannotBePartitionedAsSortedArrays() {
        assertThatThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {2, 1}, new int[0]))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input arrays are not sorted");
    }

    @Test
    @Tag("suspected-bug")
    void shouldRejectTwoEmptyArraysBecauseTheyHaveNoMedian() {
        assertThatThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[0], new int[0]))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
