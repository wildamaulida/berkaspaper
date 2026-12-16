package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class MedianOfTwoSortedArraysTest {
    @Test
    void shouldMatchMergedArrayOracleForOddAndEvenInputs() {
        int[][][] examples = {
            {{}, {1}}, {{1}, {2}}, {{1, 3}, {2}}, {{1, 2}, {3, 4}}, {{-5, -1}, {-4, 8, 10}}, {{1, 1}, {1, 1}}
        };
        for (int[][] example : examples) {
            assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(example[0], example[1]))
                .isEqualTo(mergedMedian(example[0], example[1]));
        }
    }

    @Test
    void shouldHandleAnEmptySideAndOneElementArrays() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[0], new int[] {2, 5, 9})).isEqualTo(5.0);
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {-3}, new int[0])).isEqualTo(-3.0);
    }

    @Tag("suspected-bug")
    @Test
    void shouldRejectUnsortedInputs() {
        assertThatThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {3, 1}, new int[0]))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldReportCurrentBehaviorForUnsortedInputs() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {3, 1}, new int[0])).isEqualTo(2.0);
    }

    @Tag("suspected-bug")
    @Test
    void shouldAvoidOverflowWhenAveragingExtremeValues() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {Integer.MAX_VALUE}, new int[] {Integer.MAX_VALUE}))
            .isEqualTo((double) Integer.MAX_VALUE);
    }

    @Test
    void shouldShowCurrentOverflowBehaviorForExtremeValues() {
        assertThat(MedianOfTwoSortedArrays.findMedianSortedArrays(new int[] {Integer.MAX_VALUE}, new int[] {Integer.MAX_VALUE}))
            .isEqualTo(-1.0);
    }

    @Test
    void shouldRejectNullInput() {
        assertThatThrownBy(() -> MedianOfTwoSortedArrays.findMedianSortedArrays(null, new int[0]))
            .isInstanceOf(NullPointerException.class);
    }

    private static double mergedMedian(int[] first, int[] second) {
        int[] merged = new int[first.length + second.length];
        System.arraycopy(first, 0, merged, 0, first.length);
        System.arraycopy(second, 0, merged, first.length, second.length);
        Arrays.sort(merged);
        int middle = merged.length / 2;
        return merged.length % 2 == 1 ? merged[middle] : ((long) merged[middle - 1] + merged[middle]) / 2.0;
    }
}
