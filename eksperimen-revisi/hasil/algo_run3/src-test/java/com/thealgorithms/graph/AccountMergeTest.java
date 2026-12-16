package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccountMergeTest {
    @Test
    void mergesTransitiveSharedEmailsAndSortsResults() {
        List<List<String>> accounts = List.of(
            List.of("John", "z@mail", "a@mail"),
            List.of("Mary", "mary@mail"),
            List.of("John", "a@mail", "b@mail"),
            List.of("John"),
            List.of("Solo"));

        assertThat(AccountMerge.mergeAccounts(accounts))
            .containsExactly(
                List.of("John"),
                List.of("John", "a@mail", "b@mail", "z@mail"),
                List.of("Mary", "mary@mail"),
                List.of("Solo"));
    }

    @Test
    void handlesNullEmptyDuplicateAndSameOwnerSeparateGroups() {
        assertThat(AccountMerge.mergeAccounts(null)).isEmpty();
        assertThat(AccountMerge.mergeAccounts(List.of())).isEmpty();
        assertThat(AccountMerge.mergeAccounts(List.of(
            List.of("A", "x", "x"), List.of("A", "y"))))
            .containsExactly(List.of("A", "x"), List.of("A", "y"));
    }
}
