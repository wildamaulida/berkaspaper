package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RemoveDuplicateFromStringTest {
    @Test
    void removesLaterDuplicatesAndPreservesFirstOccurrenceOrder() {
        assertThat(RemoveDuplicateFromString.removeDuplicate("banana")).isEqualTo("ban");
        assertThat(RemoveDuplicateFromString.removeDuplicate("")).isEmpty();
        assertThat(RemoveDuplicateFromString.removeDuplicate(null)).isNull();
    }
}
