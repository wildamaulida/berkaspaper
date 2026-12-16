package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GaleShapleyTest {

    @Test
    void reassignsAnEngagementWhenTheWomanPrefersANewProposal() {
        Map<String, LinkedList<String>> women = new LinkedHashMap<>();
        women.put("A", preferences("M2", "M1"));
        women.put("B", preferences("M1", "M2"));
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("M1", preferences("A", "B"));
        men.put("M2", preferences("A", "B"));

        assertThat(GaleShapley.stableMatch(women, men)).containsExactlyInAnyOrderEntriesOf(Map.of("A", "M2", "B", "M1"));
    }

    @Test
    void rejectedProposalMovesToTheManNextChoice() {
        Map<String, LinkedList<String>> women = new LinkedHashMap<>();
        women.put("A", preferences("M1", "M2"));
        women.put("B", preferences("M2", "M1"));
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("M1", preferences("A"));
        men.put("M2", preferences("A", "B"));

        assertThat(GaleShapley.stableMatch(women, men)).containsExactlyInAnyOrderEntriesOf(Map.of("A", "M1", "B", "M2"));
    }

    @Test
    void skipsMenWithNoProposals() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("M1", preferences());
        men.put("M2", null);

        assertThat(GaleShapley.stableMatch(Map.of(), men)).isEmpty();
    }

    @Test
    void keepsCurrentEngagementWhenACompetingProposalHasNoPreferenceRanking() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("M1", preferences("A"));
        men.put("M2", preferences("A"));

        assertThat(GaleShapley.stableMatch(Map.of(), men)).containsExactlyInAnyOrderEntriesOf(Map.of("A", "M1"));
    }

    private static LinkedList<String> preferences(String... names) {
        return new LinkedList<>(java.util.List.of(names));
    }
}
