package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RemoveStarsTest {
    @Test
    void eachStarRemovesClosestRemainingCharacterAndLeadingStarsAreIgnored() {
        assertThat(RemoveStars.removeStars("leet**cod*e")).isEqualTo("lecoe");
        assertThat(RemoveStars.removeStars("***ab**")).isEmpty();
        assertThat(RemoveStars.removeStars("abc")).isEqualTo("abc");
        assertThat(RemoveStars.removeStars("")).isEmpty();
    }
}
