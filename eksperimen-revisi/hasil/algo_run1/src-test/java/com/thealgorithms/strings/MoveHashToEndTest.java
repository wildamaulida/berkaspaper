package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MoveHashToEndTest {
    @Test
    void preservesNonHashOrderAndMovesAllHashes() {
        assertThat(MoveHashToEnd.moveHashToEnd("h#e#llo")).isEqualTo("hello##");
        assertThat(MoveHashToEnd.moveHashToEnd("###")).isEqualTo("###");
        assertThat(MoveHashToEnd.moveHashToEnd("abc")).isEqualTo("abc");
        assertThat(MoveHashToEnd.moveHashToEnd("")).isEmpty();
        assertThat(MoveHashToEnd.moveHashToEnd(null)).isNull();
    }
}
