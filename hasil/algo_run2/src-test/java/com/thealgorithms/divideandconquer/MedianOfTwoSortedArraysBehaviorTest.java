package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MedianOfTwoSortedArraysBehaviorTest {

    @Test
    void findsMediansForEmptySingletonAndBalancedArrays() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[0], new int[] {1, 2, 3})).isEqualTo(2.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1}, new int[] {2})).isEqualTo(1.5);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 3}, new int[] {2})).isEqualTo(2.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}))
            .isEqualTo(2.5);
    }

    @Test
    void handlesUnequalLengthsAndArraysWithRepeatedValues() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 2, 7}, new int[] {3, 4, 5, 6}))
            .isEqualTo(4.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 1}, new int[] {1, 1}))
            .isEqualTo(1.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {8, 9}, new int[0])).isEqualTo(8.5);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsUnsortedArraysWhenNoValidPartitionExists() {
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {2, 1}, new int[0]));
    }

    @Test
    @Tag("suspected-bug")
    void rejectsUnsortedArraysEvenWhenAnInvalidPartitionAppearsValid() {
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {2, 1}, new int[] {4}));
    }

    @Test
    @Tag("suspected-bug")
    void averagesExtremeValuesWithoutOverflow() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {Integer.MAX_VALUE}, new int[] {Integer.MAX_VALUE}))
            .isEqualTo((double) Integer.MAX_VALUE);
    }
}
