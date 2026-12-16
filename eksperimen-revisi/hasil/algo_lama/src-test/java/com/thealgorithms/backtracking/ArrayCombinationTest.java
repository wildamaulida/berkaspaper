package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class ArrayCombinationTest {
    @Test
    @Timeout(2)
    void generatesKnownAndSeededCombinationSetsWithoutDuplicates() {
        assertCombinations(5, 3, 10);
        Random random = new Random(0xA11CE);
        for (int i = 0; i < 12; i++) {
            int n = random.nextInt(7);
            int k = random.nextInt(n + 1);
            assertCombinations(n, k, choose(n, k));
        }
    }

    @Test
    void handlesEmptyChoiceAndReportsInvalidLengthsExactly() {
        assertThat(ArrayCombination.combination(0, 0)).containsExactly(List.of());
        assertThatThrownBy(() -> ArrayCombination.combination(3, -1))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid input: 0 ≤ k ≤ n is required.");
        assertThatThrownBy(() -> ArrayCombination.combination(2, 3))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid input: 0 ≤ k ≤ n is required.");
    }

    private static void assertCombinations(int n, int k, int count) {
        List<List<Integer>> combinations = ArrayCombination.combination(n, k);
        assertThat(combinations).hasSize(count);
        assertThat(new HashSet<>(combinations)).hasSameSizeAs(combinations);
        assertThat(combinations).allSatisfy(combination -> {
            assertThat(combination).hasSize(k).doesNotHaveDuplicates();
            assertThat(combination).isSorted();
            assertThat(combination).allSatisfy(value -> assertThat(value).isBetween(0, n - 1));
        });
    }

    private static int choose(int n, int k) {
        int result = 1;
        for (int i = 1; i <= k; i++) {
            result = result * (n - i + 1) / i;
        }
        return result;
    }
}
