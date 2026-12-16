package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinimumWaitingTimeTest {
    @Test
    void handlesEmptySingletonSortedAndNegativeDurations() {
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[0])).isZero();
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[] {7})).isZero();
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[] {1, 2, 3})).isEqualTo(4);
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[] {-2, 3, 4})).isEqualTo(-1);
    }

    @Test
    void seededInputsMatchSortedPrefixSumOracle() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] queries = new int[random.nextInt(10)];
            for (int i = 0; i < queries.length; i++) {
                queries[i] = random.nextInt(20) - 5;
            }
            assertThat(MinimumWaitingTime.minimumWaitingTime(queries)).isEqualTo(oracle(queries));
        }
    }

    @Test
    @Tag("suspected-bug")
    void shouldPreserveTheInputArray() {
        int[] queries = {4, 1, 3};
        int[] original = queries.clone();
        MinimumWaitingTime.minimumWaitingTime(queries);
        assertThat(queries).containsExactly(original);
    }

    private static int oracle(int[] input) {
        int[] sorted = input.clone();
        Arrays.sort(sorted);
        int total = 0;
        for (int i = 0; i < sorted.length; i++) {
            total += sorted[i] * (sorted.length - i - 1);
        }
        return total;
    }
}
