package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class WordsToNumberTest {

    @Test
    void parsesGroupedIntegersDecimalsAndNegativeValues() {
        assertThat(WordsToNumber.convertToBigDecimal("Twelve thousand three hundred and forty five"))
            .isEqualByComparingTo("12345");
        assertThat(WordsToNumber.convert("negative one point two zero")).isEqualTo("-1.20");
        assertThat(WordsToNumber.convertToBigDecimal("one trillion")).isEqualByComparingTo(new BigDecimal("1000000000000"));
    }

    @Test
    void rejectsNullEmptyAndUnknownInput() {
        assertThatThrownBy(() -> WordsToNumber.convert(null)).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("  ")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one banana")).isInstanceOf(WordsToNumberException.class);
    }

    @Test
    void parsesZeroHundredsConjunctionsAndDecimalOnlyValues() {
        assertThat(WordsToNumber.convert("zero")).isEqualTo("0");
        assertThat(WordsToNumber.convert("one hundred")).isEqualTo("100");
        assertThat(WordsToNumber.convert("one hundred and five")).isEqualTo("105");
        assertThat(WordsToNumber.convert("one thousand and five")).isEqualTo("1005");
        assertThat(WordsToNumber.convert("point five")).isEqualTo("0.5");
        assertThat(WordsToNumber.convert("twenty one")).isEqualTo("21");
    }

    @Test
    void rejectsMisplacedWordsAndIncompleteDecimals() {
        assertThatThrownBy(() -> WordsToNumber.convert("one and five")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one hundred and")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("twenty hundred")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one thousand thousand")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one zero")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one point")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one point thousand")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("negative negative one")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one negative")).isInstanceOf(WordsToNumberException.class);
    }
}
