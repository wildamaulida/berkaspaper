package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class RomanToIntegerTest {
    @Test
    void convertsStandardAndLowercaseNumerals() {
        assertThat(RomanToInteger.romanToInt("MCMXCIV")).isEqualTo(1994);
        assertThat(RomanToInteger.romanToInt("xiv")).isEqualTo(14);
        assertThat(RomanToInteger.romanToInt("")).isZero();
    }

    @Test
    void rejectsUnknownSymbolsAndNull() {
        assertThatIllegalArgumentException().isThrownBy(() -> RomanToInteger.romanToInt("AXQ"));
        assertThatNullPointerException().isThrownBy(() -> RomanToInteger.romanToInt(null));
    }
}
