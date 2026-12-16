package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RemoveStarsTest {

    @Test
    void eachStarRemovesThePreviousCharacterWhenPresent() {
        assertThat(RemoveStars.removeStars("leet**cod*e")).isEqualTo("lecoe");
        assertThat(RemoveStars.removeStars("***a")).isEqualTo("a");
        assertThat(RemoveStars.removeStars("abc")).isEqualTo("abc");
    }
}
