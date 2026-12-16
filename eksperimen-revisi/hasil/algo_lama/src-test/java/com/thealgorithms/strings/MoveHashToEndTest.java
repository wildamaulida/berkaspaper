package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.Test;

class MoveHashToEndTest {
    @ParameterizedTest
    @NullAndEmptySource
    void preservesNullAndEmptyInputs(String input) {
        assertThat(MoveHashToEnd.moveHashToEnd(input)).isEqualTo(input);
    }

    @Test
    void movesHashesToEndStablyAndPreservesSurrogatePairs() {
        assertThat(MoveHashToEnd.moveHashToEnd("h#e#l#llo")).isEqualTo("helllo###");
        assertThat(MoveHashToEnd.moveHashToEnd("####")).isEqualTo("####");
        assertThat(MoveHashToEnd.moveHashToEnd("#a#")).isEqualTo("a##");
        assertThat(MoveHashToEnd.moveHashToEnd("😀#x")).isEqualTo("😀x#");
    }
}
