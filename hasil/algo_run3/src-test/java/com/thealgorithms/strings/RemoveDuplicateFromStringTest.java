package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RemoveDuplicateFromStringTest {

    @Test
    void keepsFirstOccurrenceOfEachCharacter() {
        assertThat(RemoveDuplicateFromString.removeDuplicate("banana")).isEqualTo("ban");
        assertThat(RemoveDuplicateFromString.removeDuplicate("")).isEmpty();
        assertThat(RemoveDuplicateFromString.removeDuplicate(null)).isNull();
    }
}
