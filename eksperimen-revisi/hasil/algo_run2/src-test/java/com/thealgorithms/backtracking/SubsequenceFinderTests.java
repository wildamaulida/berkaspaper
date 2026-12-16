package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubsequenceFinderTests {
    @Test
    void returnsEverySubsequenceInTraversalOrder() {
        assertThat(SubsequenceFinder.generateAll(List.of(1, 2)))
            .containsExactly(List.of(), List.of(2), List.of(1), List.of(1, 2));
    }

    @Test
    void includesEmptySubsequenceForEmptyInput() {
        assertThat(SubsequenceFinder.generateAll(List.of())).containsExactly(List.of());
    }
}
