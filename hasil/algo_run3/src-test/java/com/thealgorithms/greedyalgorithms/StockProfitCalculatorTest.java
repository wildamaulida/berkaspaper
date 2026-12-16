package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StockProfitCalculatorTest {

    @Test
    void computesBestSingleBuyAndSellProfit() {
        assertThat(StockProfitCalculator.maxProfit(new int[] {7, 1, 5, 3, 6, 4})).isEqualTo(5);
        assertThat(StockProfitCalculator.maxProfit(new int[] {1, 2, 100, 0, 1})).isEqualTo(99);
    }

    @Test
    void returnsZeroWhenProfitIsUnavailableOrPricesAreMissing() {
        assertThat(StockProfitCalculator.maxProfit(new int[] {7, 6, 4, 3, 1})).isZero();
        assertThat(StockProfitCalculator.maxProfit(new int[] {5})).isZero();
        assertThat(StockProfitCalculator.maxProfit(new int[0])).isZero();
        assertThat(StockProfitCalculator.maxProfit(null)).isZero();
    }
}
