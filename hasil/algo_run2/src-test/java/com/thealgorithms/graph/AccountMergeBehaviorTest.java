package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccountMergeBehaviorTest {

    @Test
    void mergesTransitiveEmailOverlapAndSortsResults() {
        List<List<String>> accounts =
            List.of(
                List.of("John", "john@mail.com", "john2@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "john2@mail.com", "john3@mail.com"),
                List.of("Solo"));

        assertThat(AccountMerge.mergeAccounts(accounts))
            .containsExactly(
                List.of("John", "john2@mail.com", "john3@mail.com", "john@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("Solo"));
    }

    @Test
    void handlesNullAndEmptyInput() {
        assertThat(AccountMerge.mergeAccounts(null)).isEmpty();
        assertThat(AccountMerge.mergeAccounts(List.of())).isEmpty();
    }

    @Test
    void sortsDisjointAccountsWithTheSameNameByEmailAndPlacesEmptyAccountFirst() {
        List<List<String>> accounts =
            List.of(
                List.of("Alex", "z@example.com"),
                List.of("Alex"),
                List.of("Alex", "a@example.com"));

        assertThat(AccountMerge.mergeAccounts(accounts))
            .containsExactly(
                List.of("Alex"),
                List.of("Alex", "a@example.com"),
                List.of("Alex", "z@example.com"));
    }
}
