package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Random;
import org.junit.jupiter.api.Test;

class StockProfitCalculatorTest {
    @Test
    void findsBestSingleTransactionAndHandlesNoTradeCases() {
        assertThat(StockProfitCalculator.maxProfit(new int[] {7, 1, 5, 3, 6, 4})).isEqualTo(5);
        assertThat(StockProfitCalculator.maxProfit(new int[] {7, 6, 4, 3, 1})).isZero();
        assertThat(StockProfitCalculator.maxProfit(new int[0])).isZero();
        assertThat(StockProfitCalculator.maxProfit(null)).isZero();
        assertThat(StockProfitCalculator.maxProfit(new int[] {4})).isZero();
    }

    @Test
    void seededPricesMatchBruteForceAndAreNotMutated() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] prices = new int[random.nextInt(10)];
            for (int i = 0; i < prices.length; i++) {
                prices[i] = random.nextInt(30) - 10;
            }
            int[] original = prices.clone();
            assertThat(StockProfitCalculator.maxProfit(prices)).isEqualTo(bruteForce(prices));
            assertThat(prices).containsExactly(original);
        }
    }

    private static int bruteForce(int[] prices) {
        int profit = 0;
        for (int buy = 0; buy < prices.length; buy++) {
            for (int sell = buy + 1; sell < prices.length; sell++) {
                profit = Math.max(profit, prices[sell] - prices[buy]);
            }
        }
        return profit;
    }
}
