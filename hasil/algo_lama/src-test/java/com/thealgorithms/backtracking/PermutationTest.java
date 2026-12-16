package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class PermutationTest {
    @Test
    @Timeout(2)
    void producesAllUniquePermutationsWithoutChangingInput() {
        String[] input = {"a", "b", "c", "d"};
        List<String[]> results = Permutation.permutation(input);
        Set<List<String>> permutations = new HashSet<>();

        for (String[] result : results) {
            assertThat(result).containsExactlyInAnyOrder(input);
            permutations.add(Arrays.asList(result));
        }

        assertThat(results).hasSize(24);
        assertThat(permutations).hasSize(24);
        assertThat(input).containsExactly("a", "b", "c", "d");
        assertThat(Permutation.permutation(new String[0])).singleElement().satisfies(result -> assertThat(result).isEmpty());
    }

    @Test
    @Timeout(2)
    void seededSmallInputsRetainTheSameMultisetForEveryPermutation() {
        for (int size = 1; size <= 5; size++) {
            Integer[] input = new Integer[size];
            for (int index = 0; index < size; index++) {
                input[index] = index * 3 - 4;
            }
            List<Integer[]> results = Permutation.permutation(input);
            assertThat(results).hasSize(factorial(size));
            assertThat(results).allSatisfy(result -> assertThat(result).containsExactlyInAnyOrder(input));
        }
    }

    private static int factorial(int value) {
        int result = 1;
        for (int i = 2; i <= value; i++) {
            result *= i;
        }
        return result;
    }
}
