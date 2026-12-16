package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class HopcroftKarpTest {
    @Test
    void findsMaximumMatchingAndExposesDefensiveMatchCopies() {
        List<List<Integer>> adjacency =
            List.of(List.of(0, 1), List.of(0), List.of(1, 2), List.of());
        HopcroftKarp matcher = new HopcroftKarp(4, 3, adjacency);

        assertThat(matcher.maxMatching()).isEqualTo(3);
        int[] left = matcher.getLeftMatches();
        int[] right = matcher.getRightMatches();
        assertThat(left).hasSize(4);
        assertThat(right).hasSize(3);
        assertThat(left).contains(-1);
        left[0] = 99;
        right[0] = 99;
        assertThat(matcher.getLeftMatches()).doesNotContain(99);
        assertThat(matcher.getRightMatches()).doesNotContain(99);
        assertThat(new HopcroftKarp(2, 3, List.of(List.of(), List.of())).maxMatching()).isZero();
    }

    @Test
    void matchesBruteForceReferenceForSeededSmallBipartiteGraphs() {
        Random random = new Random(9472);
        for (int sample = 0; sample < 30; sample++) {
            int left = 1 + random.nextInt(5);
            int right = 1 + random.nextInt(5);
            List<List<Integer>> adjacency = new ArrayList<>();
            for (int u = 0; u < left; u++) {
                List<Integer> neighbors = new ArrayList<>();
                for (int v = 0; v < right; v++) {
                    if (random.nextBoolean()) {
                        neighbors.add(v);
                    }
                }
                adjacency.add(neighbors);
            }
            assertThat(new HopcroftKarp(left, right, adjacency).maxMatching())
                .as("sample %s", sample)
                .isEqualTo(bruteMatching(adjacency, 0, 0));
        }
    }

    private static int bruteMatching(List<List<Integer>> adjacency, int left, int usedRight) {
        if (left == adjacency.size()) {
            return 0;
        }
        int best = bruteMatching(adjacency, left + 1, usedRight);
        for (int right : adjacency.get(left)) {
            int bit = 1 << right;
            if ((usedRight & bit) == 0) {
                best = Math.max(best, 1 + bruteMatching(adjacency, left + 1, usedRight | bit));
            }
        }
        return best;
    }
}
