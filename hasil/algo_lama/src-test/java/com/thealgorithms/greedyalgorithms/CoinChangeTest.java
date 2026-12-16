package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CoinChangeTest {
    @Test
    void returnsCanonicalGreedyCoinsForZeroAndPositiveAmounts() {
        assertThat(CoinChange.coinChangeProblem(1234)).containsExactly(500, 500, 100, 100, 20, 10, 2, 2);
        assertThat(CoinChange.coinChangeProblem(0)).isEmpty();
        assertThat(CoinChange.coinChangeProblem(-8)).isEmpty();
        assertThat(CoinChange.coinChangeProblem(1)).containsExactly(1);
    }

    @Test
    void seededAmountsMatchIndependentDenominationOracle() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int amount = random.nextInt(10_000);
            assertThat(CoinChange.coinChangeProblem(amount)).containsExactlyElementsOf(oracle(amount));
        }
    }

    private static ArrayList<Integer> oracle(int amount) {
        int[] denominations = {2000, 500, 100, 50, 20, 10, 5, 2, 1};
        ArrayList<Integer> result = new ArrayList<>();
        for (int denomination : denominations) {
            while (amount >= denomination) {
                result.add(denomination);
                amount -= denomination;
            }
        }
        return result;
    }
}
