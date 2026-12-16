package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

final class WordsToNumberTest {
    @Test
    void shouldParseIntegerDecimalAndNegativePhrases() {
        assertThat(WordsToNumber.convertToBigDecimal("One Hundred Twenty Three")).isEqualTo(new BigDecimal("123"));
        assertThat(WordsToNumber.convertToBigDecimal("one-thousand, two hundred and thirty-four"))
            .isEqualTo(new BigDecimal("1234"));
        assertThat(WordsToNumber.convertToBigDecimal("Negative Twelve Point Zero Five"))
            .isEqualTo(new BigDecimal("-12.05"));
        assertThat(WordsToNumber.convertToBigDecimal("One Trillion")).isEqualTo(new BigDecimal("1000000000000"));
    }

    @Test
    void shouldRoundTripNumberToWordsForRepresentativeValues() {
        for (int value : new int[] {0, 1, 19, 105, 12345, 1000001, 2000000000}) {
            String words = NumberToWords.convert(BigDecimal.valueOf(value));
            assertThat(WordsToNumber.convertToBigDecimal(words)).isEqualTo(BigDecimal.valueOf(value));
        }
    }

    @Test
    void shouldReportNullEmptyAndMalformedInput() {
        assertThatThrownBy(() -> WordsToNumber.convert(null))
            .isInstanceOf(WordsToNumberException.class)
            .hasMessage("Invalid Input. 'null' or empty input provided");
        assertThatThrownBy(() -> WordsToNumber.convert("   "))
            .isInstanceOf(WordsToNumberException.class)
            .hasMessage("Invalid Input. 'null' or empty input provided");
        assertThatThrownBy(() -> WordsToNumber.convert("One banana"))
            .isInstanceOf(WordsToNumberException.class).hasMessage("Invalid Input. Unknown Word: banana");
        assertThatThrownBy(() -> WordsToNumber.convert("One Point"))
            .isInstanceOf(WordsToNumberException.class).hasMessage("Invalid Input. Decimal part is missing numbers.");
    }
}
