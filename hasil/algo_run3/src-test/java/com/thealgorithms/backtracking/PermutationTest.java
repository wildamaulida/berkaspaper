package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class PermutationTest {
    @Test
    void returnsEveryPermutationWithoutMutatingInput() {
        String[] input = {"a", "b", "c"};

        assertThat(Permutation.permutation(input).stream().map(Arrays::toString))
            .containsExactlyInAnyOrder("[a, b, c]", "[a, c, b]", "[b, a, c]", "[b, c, a]", "[c, b, a]", "[c, a, b]");
        assertThat(input).containsExactly("a", "b", "c");
    }

    @Test
    void handlesEmptyAndSingletonArrays() {
        assertThat(Permutation.permutation(new String[0])).hasSize(1);
        assertThat(Permutation.permutation(new String[0]).getFirst()).isEmpty();
        assertThat(Permutation.permutation(new String[] {"only"})).containsExactly(new String[] {"only"});
    }
}
