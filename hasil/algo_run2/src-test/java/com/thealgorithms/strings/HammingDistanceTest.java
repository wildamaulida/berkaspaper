package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class HammingDistanceTest {

    @ParameterizedTest
    @CsvSource({"'karolin', 'kathrin', 3", "'10101', '10101', 0", "'', '', 0"})
    void shouldCountPositionsWithDifferentCharacters(String first, String second, int expectedDistance) {
        assertThat(HammingDistance.calculateHammingDistance(first, second)).isEqualTo(expectedDistance);
    }

    @Test
    void shouldRejectStringsOfDifferentLengths() {
        assertThatIllegalArgumentException().isThrownBy(() -> HammingDistance.calculateHammingDistance("abc", "ab"));
    }

    @Test
    void shouldRejectNullStrings() {
        assertThatIllegalArgumentException().isThrownBy(() -> HammingDistance.calculateHammingDistance(null, "a"));
        assertThatIllegalArgumentException().isThrownBy(() -> HammingDistance.calculateHammingDistance("a", null));
    }
}
