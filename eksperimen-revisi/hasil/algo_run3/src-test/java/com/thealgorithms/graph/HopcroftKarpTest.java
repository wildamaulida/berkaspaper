package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class HopcroftKarpTest {
    @Test
    void findsMaximumMatchingAndExposesConsistentPairs() {
        HopcroftKarp matcher = new HopcroftKarp(3, 3, List.of(
            List.of(0, 1), List.of(0), List.of(1, 2)));

        assertThat(matcher.maxMatching()).isEqualTo(3);
        assertThat(matcher.getLeftMatches()).containsExactly(1, 0, 2);
        assertThat(matcher.getRightMatches()).containsExactly(1, 0, 2);
        int[] matches = matcher.getLeftMatches();
        matches[0] = -1;
        assertThat(matcher.getLeftMatches()).containsExactly(1, 0, 2);
    }

    @Test
    void supportsEmptySidesAndUnmatchableVertices() {
        assertThat(new HopcroftKarp(0, 2, List.of()).maxMatching()).isZero();
        HopcroftKarp matcher = new HopcroftKarp(2, 1, List.of(List.of(0), List.of(0)));
        assertThat(matcher.maxMatching()).isEqualTo(1);
        assertThat(matcher.getRightMatches()).containsExactly(0);
    }
}
