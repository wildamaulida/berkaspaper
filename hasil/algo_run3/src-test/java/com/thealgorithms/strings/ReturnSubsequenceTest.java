package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReturnSubsequenceTest {

    @Test
    void returnsAllSubsequencesIncludingEmptyInStableOrder() {
        assertThat(ReturnSubsequence.getSubsequences("ab")).containsExactly("", "b", "a", "ab");
        assertThat(ReturnSubsequence.getSubsequences("")).containsExactly("");
    }
}
