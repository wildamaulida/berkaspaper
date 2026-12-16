package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class CombinationSumTest {
    @Test
    @Timeout(2)
    void findsCanonicalSolutionsOnceAndSortsEachSolution() {
        List<List<Integer>> result = CombinationSum.combinationSum(new int[] {2, 3, 6, 7}, 7);

        assertThat(result).containsExactlyInAnyOrder(List.of(2, 2, 3), List.of(7));
        assertThat(new HashSet<>(result)).hasSameSizeAs(result);
        assertThat(result).allSatisfy(combination -> {
            assertThat(combination).isSorted();
            assertThat(combination.stream().mapToInt(Integer::intValue).sum()).isEqualTo(7);
        });
    }

    @Test
    @Timeout(2)
    void matchesSeededSmallCasesAgainstIndependentEnumeration() {
        Random random = new Random(0xC0B1L);
        for (int trial = 0; trial < 10; trial++) {
            int[] candidates = {1 + random.nextInt(3), 4 + random.nextInt(3), 7 + random.nextInt(3)};
            int target = random.nextInt(16);
            List<List<Integer>> actual = CombinationSum.combinationSum(candidates.clone(), target);
            assertThat(new HashSet<>(actual)).hasSameSizeAs(actual);
            assertThat(new HashSet<>(actual)).isEqualTo(new HashSet<>(reference(candidates, target, 0)));
        }
    }

    @Test
    @Timeout(2)
    @Tag("suspected-bug")
    void doesNotReturnDuplicateCombinationsForDuplicateCandidates() {
        List<List<Integer>> result = CombinationSum.combinationSum(new int[] {1, 1, 4}, 4);
        assertThat(result).containsExactlyInAnyOrder(List.of(1, 1, 1, 1), List.of(4));
        assertThat(new HashSet<>(result)).hasSameSizeAs(result);
    }

    @Test
    @Timeout(2)
    void handlesNoCandidatesAndZeroTarget() {
        assertThat(CombinationSum.combinationSum(null, 5)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[0], 5)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[] {2, 3}, 0)).containsExactly(List.of());
    }

    private static List<List<Integer>> reference(int[] candidates, int remaining, int start) {
        List<List<Integer>> result = new ArrayList<>();
        if (remaining == 0) {
            result.add(List.of());
            return result;
        }
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        for (int i = start; i < sorted.length; i++) {
            if (sorted[i] > remaining) {
                break;
            }
            for (List<Integer> suffix : reference(sorted, remaining - sorted[i], i)) {
                List<Integer> combination = new ArrayList<>();
                combination.add(sorted[i]);
                combination.addAll(suffix);
                result.add(combination);
            }
        }
        return result;
    }
}
