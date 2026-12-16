package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MoveHashToEndTest {

    @Test
    void preservesNonHashesAndMovesAllHashesToSuffix() {
        assertThat(MoveHashToEnd.moveHashToEnd("a#b##c")).isEqualTo("abc###");
        assertThat(MoveHashToEnd.moveHashToEnd("###")).isEqualTo("###");
        assertThat(MoveHashToEnd.moveHashToEnd(null)).isNull();
        assertThat(MoveHashToEnd.moveHashToEnd("")).isEmpty();
    }
}
