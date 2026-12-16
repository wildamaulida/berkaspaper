package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MergeIntervalsTest {
    @Test
    void mergesCanonicalTouchingAndEmptyIntervals() {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        assertThat(MergeIntervals.merge(intervals)).isDeepEqualTo(new int[][] {{1, 6}, {8, 10}, {15, 18}});
        assertThat(MergeIntervals.merge(new int[][] {{1, 2}, {2, 4}, {8, 9}})).isDeepEqualTo(new int[][] {{1, 4}, {8, 9}});
        assertThat(MergeIntervals.merge(new int[0][0])).isEmpty();
    }

    @Test
    void randomizedIntervalsMatchIndependentSortAndMergeOracle() {
        Random random = new Random(42);
        for (int trial = 0; trial < 80; trial++) {
            int[][] intervals = new int[random.nextInt(9)][2];
            for (int[] interval : intervals) {
                interval[0] = random.nextInt(20) - 10;
                interval[1] = interval[0] + random.nextInt(7);
            }
            int[][] expected = oracle(intervals);
            assertThat(MergeIntervals.merge(intervals)).isDeepEqualTo(expected);
        }
    }

    @Test
    @Tag("suspected-bug")
    void shouldNotReorderOrMutateInputRows() {
        int[][] intervals = {{5, 8}, {1, 3}, {2, 6}};
        int[][] original = copy(intervals);
        MergeIntervals.merge(intervals);
        assertThat(intervals).isDeepEqualTo(original);
    }

    @Test
    void nullInputThrowsExactNullPointerException() {
        assertThatThrownBy(() -> MergeIntervals.merge(null)).isInstanceOf(NullPointerException.class);
    }

    private static int[][] oracle(int[][] source) {
        int[][] sorted = copy(source);
        Arrays.sort(sorted, (first, second) -> Integer.compare(first[0], second[0]));
        java.util.ArrayList<int[]> result = new java.util.ArrayList<>();
        for (int[] current : sorted) {
            if (result.isEmpty() || current[0] > result.get(result.size() - 1)[1]) {
                result.add(current.clone());
            } else {
                result.get(result.size() - 1)[1] = Math.max(result.get(result.size() - 1)[1], current[1]);
            }
        }
        return result.toArray(new int[0][]);
    }

    private static int[][] copy(int[][] source) {
        return Arrays.stream(source).map(int[]::clone).toArray(int[][]::new);
    }
}
