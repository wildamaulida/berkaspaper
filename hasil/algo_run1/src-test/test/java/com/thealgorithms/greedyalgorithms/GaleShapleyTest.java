package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GaleShapleyTest {
    @Test
    void returnsStableMatchesWhenAnInitialProposalIsRejected() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("A", preferences("X", "Y"));
        men.put("B", preferences("X", "Y"));
        Map<String, LinkedList<String>> women = new LinkedHashMap<>();
        women.put("X", preferences("A", "B"));
        women.put("Y", preferences("B", "A"));

        assertThat(GaleShapley.stableMatch(women, men)).containsOnly(entry("X", "A"), entry("Y", "B"));
    }

    @Test
    void allowsAnEngagementToSwitchToThePreferredProposer() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("A", preferences("X", "Y"));
        men.put("B", preferences("X", "Y"));
        Map<String, LinkedList<String>> women = new LinkedHashMap<>();
        women.put("X", preferences("B", "A"));
        women.put("Y", preferences("A", "B"));

        assertThat(GaleShapley.stableMatch(women, men)).containsOnly(entry("X", "B"), entry("Y", "A"));
    }

    @Test
    void ignoresMenWithoutProposalsAndHandlesEmptyInputs() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("A", new LinkedList<>());
        men.put("B", preferences("X"));

        assertThat(GaleShapley.stableMatch(Map.of("X", preferences("B")), men)).containsOnly(entry("X", "B"));
        assertThat(GaleShapley.stableMatch(Map.of(), Map.of())).isEmpty();
    }

    private static LinkedList<String> preferences(String... names) {
        return new LinkedList<>(java.util.List.of(names));
    }

    private static Map.Entry<String, String> entry(String woman, String man) {
        return Map.entry(woman, man);
    }
}
