package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class NumberToWordsTest {
    @Test
    void convertsWholeNumbersAcrossGroups() {
        assertThat(NumberToWords.convert(BigDecimal.ZERO)).isEqualTo("Zero");
        assertThat(NumberToWords.convert(new BigDecimal("42"))).isEqualTo("Forty Two");
        assertThat(NumberToWords.convert(new BigDecimal("19"))).isEqualTo("Nineteen");
        assertThat(NumberToWords.convert(new BigDecimal("20"))).isEqualTo("Twenty");
        assertThat(NumberToWords.convert(new BigDecimal("100"))).isEqualTo("One Hundred");
        assertThat(NumberToWords.convert(new BigDecimal("101"))).isEqualTo("One Hundred One");
        assertThat(NumberToWords.convert(new BigDecimal("1005"))).isEqualTo("One Thousand Five");
        assertThat(NumberToWords.convert(new BigDecimal("1000002"))).isEqualTo("One Million Two");
        assertThat(NumberToWords.convert(null)).isEqualTo("Invalid Input");
    }

    @Test
    void convertsNegativeAndFractionalValues() {
        assertThat(NumberToWords.convert(new BigDecimal("-12.30"))).isEqualTo("Negative Twelve Point Three Zero");
        assertThat(NumberToWords.convert(new BigDecimal("0.05"))).isEqualTo("Zero Point Zero Five");
    }
}
