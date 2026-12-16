package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MedianOfTwoSortedArraysTest {
    @Test
    void findsOddAndEvenMediansWithEitherArraySmaller() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 3}, new int[] {2})).isEqualTo(2);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4})).isEqualTo(2.5);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {2, 3, 4}, new int[] {1})).isEqualTo(2.5);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[0], new int[] {1, 2, 3})).isEqualTo(2);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {8, 9}, new int[] {1, 2, 3, 4, 5, 6, 7})).isEqualTo(5);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {1, 2, 3, 4, 5}, new int[] {6, 7, 8, 9, 10}))
            .isEqualTo(5.5);
    }

    @Test
    void handlesNegativeValuesAndIntegerExtremesWithoutSentinelConfusion() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {Integer.MIN_VALUE}, new int[] {Integer.MAX_VALUE}))
            .isEqualTo(-0.5);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsTwoEmptyArrays() {
        assertThatThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[0], new int[0]))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void requiresSortedInput() {
        assertThatThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {2, 1}, new int[] {3}))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void averagesIntegerExtremesWithoutOverflow() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {Integer.MAX_VALUE}, new int[] {Integer.MAX_VALUE}))
            .isEqualTo((double) Integer.MAX_VALUE);
    }
}
