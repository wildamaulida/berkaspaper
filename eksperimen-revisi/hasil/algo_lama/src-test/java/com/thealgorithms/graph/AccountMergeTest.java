package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccountMergeTest {
    @Test
    void mergesTransitiveEmailOverlapAndSortsNamesAndEmails() {
        List<List<String>> accounts =
            List.of(
                List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com"));

        assertThat(AccountMerge.mergeAccounts(accounts))
            .containsExactly(
                List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
                List.of("John", "johnnybravo@mail.com"),
                List.of("Mary", "mary@mail.com"));
    }

    @Test
    void keepsEmailFreeAccountsSeparateAndOrdersSameNameGroups() {
        assertThat(AccountMerge.mergeAccounts(
            List.of(List.of("Sam"), List.of("Sam", "z@example.com"), List.of("Sam", "a@example.com"))))
            .containsExactly(
                List.of("Sam"),
                List.of("Sam", "a@example.com"),
                List.of("Sam", "z@example.com"));
    }

    @Test
    void nullAndEmptyInputProduceNoAccounts() {
        assertThat(AccountMerge.mergeAccounts(null)).isEmpty();
        assertThat(AccountMerge.mergeAccounts(List.of())).isEmpty();
    }
}
