package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class NumberToWordsTest {

    @Test
    void spellsWholeAndFractionalValues() {
        assertThat(NumberToWords.convert(BigDecimal.ZERO)).isEqualTo("Zero");
        assertThat(NumberToWords.convert(new BigDecimal("1000002.05"))).isEqualTo("One Million Two Point Zero Five");
        assertThat(NumberToWords.convert(new BigDecimal("-12.3"))).isEqualTo("Negative Twelve Point Three");
    }

    @Test
    void handlesNullAndLargeWholeNumbers() {
        assertThat(NumberToWords.convert(null)).isEqualTo("Invalid Input");
        assertThat(NumberToWords.convert(new BigDecimal("1000000000000"))).isEqualTo("One Trillion");
    }

    @Test
    void spellsTensAndHundredsAtChunkBoundaries() {
        assertThat(NumberToWords.convert(new BigDecimal("20"))).isEqualTo("Twenty");
        assertThat(NumberToWords.convert(new BigDecimal("21"))).isEqualTo("Twenty One");
        assertThat(NumberToWords.convert(new BigDecimal("100"))).isEqualTo("One Hundred");
        assertThat(NumberToWords.convert(new BigDecimal("101"))).isEqualTo("One Hundred One");
    }
}
