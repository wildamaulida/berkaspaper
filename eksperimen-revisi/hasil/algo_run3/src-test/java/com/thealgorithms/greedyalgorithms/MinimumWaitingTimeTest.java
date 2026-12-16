package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinimumWaitingTimeTest {

    @Test
    void sortsQueriesAndComputesTotalWaitingTime() {
        int[] queries = {3, 2, 1};

        assertThat(MinimumWaitingTime.minimumWaitingTime(queries)).isEqualTo(4);
        assertThat(queries).containsExactly(1, 2, 3);
    }

    @Test
    void returnsZeroForZeroOrOneQuery() {
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[0])).isZero();
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[] {9})).isZero();
    }
}
