package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class HopcroftKarpBehaviorTest {

    @Test
    void findsMaximumMatchingAndExposesConsistentPairs() {
        HopcroftKarp matcher = new HopcroftKarp(3, 3, List.of(List.of(0, 1), List.of(0), List.of(1, 2)));

        assertThat(matcher.maxMatching()).isEqualTo(3);
        int[] left = matcher.getLeftMatches();
        int[] right = matcher.getRightMatches();
        assertThat(left).containsOnlyOnce(0, 1, 2);
        for (int u = 0; u < left.length; u++) {
            assertThat(right[left[u]]).isEqualTo(u);
        }
        left[0] = -1;
        assertThat(matcher.getLeftMatches()[0]).isNotEqualTo(-1);
    }

    @Test
    void handlesEmptyAndUnmatchablePartitions() {
        assertThat(new HopcroftKarp(0, 0, List.of()).maxMatching()).isZero();
        assertThat(new HopcroftKarp(2, 1, List.of(List.of(), List.of())).maxMatching()).isZero();
        assertThat(new HopcroftKarp(2, 1, List.of(List.of(0), List.of(0))).maxMatching()).isEqualTo(1);
    }
}
