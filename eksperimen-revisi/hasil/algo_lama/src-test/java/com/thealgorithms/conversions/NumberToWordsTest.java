package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

final class NumberToWordsTest {
    @Test
    void shouldConvertWholeAndFractionalValuesToWords() {
        assertThat(NumberToWords.convert(new BigDecimal("0"))).isEqualTo("Zero");
        assertThat(NumberToWords.convert(new BigDecimal("12345")))
            .isEqualTo("Twelve Thousand Three Hundred Forty Five");
        assertThat(NumberToWords.convert(new BigDecimal("-12.05"))).isEqualTo("Negative Twelve Point Zero Five");
        assertThat(NumberToWords.convert(new BigDecimal("1000000000000")))
            .isEqualTo("One Trillion");
    }

    @Test
    void shouldPreserveFractionalScaleAndReturnInvalidInputForNull() {
        assertThat(NumberToWords.convert(new BigDecimal("1.2300"))).isEqualTo("One Point Two Three Zero Zero");
        assertThat(NumberToWords.convert(null)).isEqualTo("Invalid Input");
    }
}
