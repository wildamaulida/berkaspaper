package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CoinChangeTest {

    @Test
    void usesStandardDenominationsInDescendingOrder() {
        assertThat(CoinChange.coinChangeProblem(289)).containsExactly(100, 100, 50, 20, 10, 5, 2, 2);
    }

    @Test
    void returnsNoCoinsForNonPositiveAmounts() {
        assertThat(CoinChange.coinChangeProblem(0)).isEmpty();
        assertThat(CoinChange.coinChangeProblem(-8)).isEmpty();
    }
}
