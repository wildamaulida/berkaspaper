package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubsequenceFinderTest {
    @Test
    void returnsEverySubsequenceInRecursiveBranchOrder() {
        assertThat(SubsequenceFinder.generateAll(List.of(1, 2)))
            .containsExactly(List.of(), List.of(2), List.of(1), List.of(1, 2));
    }

    @Test
    void handlesEmptySingletonAndRepeatedElements() {
        assertThat(SubsequenceFinder.generateAll(List.of())).containsExactly(List.of());
        assertThat(SubsequenceFinder.generateAll(List.of("x"))).containsExactly(List.of(), List.of("x"));
        assertThat(SubsequenceFinder.generateAll(List.of("x", "x")))
            .containsExactly(List.of(), List.of("x"), List.of("x"), List.of("x", "x"));
    }
}
