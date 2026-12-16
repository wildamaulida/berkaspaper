package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class HopcroftKarpTest {
    @Test
    void findsMaximumMatchingAndExposesBothSides() {
        HopcroftKarp matching = new HopcroftKarp(2, 2, List.of(List.of(0, 1), List.of(1)));
        assertThat(matching.maxMatching()).isEqualTo(2);
        assertThat(matching.getLeftMatches()).containsExactly(0, 1);
        assertThat(matching.getRightMatches()).containsExactly(0, 1);
    }

    @Test
    void handlesUnmatchedAndEmptyPartitions() {
        HopcroftKarp matching = new HopcroftKarp(3, 2, List.of(List.of(0), List.of(0), List.of()));
        assertThat(matching.maxMatching()).isEqualTo(1);
        assertThat(matching.getLeftMatches()).containsExactly(0, -1, -1);
        assertThat(matching.getRightMatches()).containsExactly(0, -1);
        assertThat(new HopcroftKarp(0, 0, List.of()).maxMatching()).isZero();
    }
}
