package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CoinChangeTest {
    @Test
    void returnsGreedyCoinsInDescendingDenominationOrder() {
        assertThat(CoinChange.coinChangeProblem(286)).containsExactly(100, 100, 50, 20, 10, 5, 1);
        assertThat(CoinChange.coinChangeProblem(2000)).containsExactly(2000);
    }

    @Test
    void returnsNoCoinsForNonPositiveAmounts() {
        assertThat(CoinChange.coinChangeProblem(0)).isEmpty();
        assertThat(CoinChange.coinChangeProblem(-8)).isEmpty();
    }
}
