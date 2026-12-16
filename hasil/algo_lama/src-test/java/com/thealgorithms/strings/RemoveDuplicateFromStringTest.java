package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.Test;

class RemoveDuplicateFromStringTest {
    @ParameterizedTest
    @NullAndEmptySource
    void preservesNullAndEmptyValues(String input) {
        assertThat(RemoveDuplicateFromString.removeDuplicate(input)).isEqualTo(input);
    }

    @Test
    void removesRepeatedUtf16CodeUnitsAndPreservesFirstOccurrenceOrder() {
        assertThat(RemoveDuplicateFromString.removeDuplicate("banana")).isEqualTo("ban");
        assertThat(RemoveDuplicateFromString.removeDuplicate("aabcc")).isEqualTo("abc");
        assertThat(RemoveDuplicateFromString.removeDuplicate("éé")).isEqualTo("é");
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeduplicateCompleteSupplementaryCharactersInsteadOfUtf16Halves() {
        assertThat(RemoveDuplicateFromString.removeDuplicate("😀😃😀")).isEqualTo("😀😃");
    }
}
