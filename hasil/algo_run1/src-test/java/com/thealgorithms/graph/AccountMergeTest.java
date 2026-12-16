package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccountMergeTest {
    @Test
    void mergesTransitiveEmailOverlapAndSortsOutput() {
        List<List<String>> accounts = List.of(
            List.of("John", "z@mail", "a@mail"),
            List.of("Mary", "m@mail"),
            List.of("John", "a@mail", "b@mail"));

        assertThat(AccountMerge.mergeAccounts(accounts))
            .containsExactly(List.of("John", "a@mail", "b@mail", "z@mail"), List.of("Mary", "m@mail"));
    }

    @Test
    void keepsEmailFreeAccountsAndGroupsWithSameNameSeparate() {
        assertThat(AccountMerge.mergeAccounts(List.of(
            List.of("Alex"), List.of("Alex", "b@mail"), List.of("Alex", "a@mail"))))
            .containsExactly(List.of("Alex"), List.of("Alex", "a@mail"), List.of("Alex", "b@mail"));
    }

    @Test
    void returnsEmptyForNullOrEmptyInput() {
        assertThat(AccountMerge.mergeAccounts(null)).isEmpty();
        assertThat(AccountMerge.mergeAccounts(List.of())).isEmpty();
    }
}
