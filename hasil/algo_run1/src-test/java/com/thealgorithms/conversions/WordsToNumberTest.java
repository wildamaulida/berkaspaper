package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class WordsToNumberTest {
    @Test
    void parsesIntegersDecimalsAndNegativeValues() {
        assertThat(WordsToNumber.convert("Two hundred and thirty-five")).isEqualTo("235");
        assertThat(WordsToNumber.convertToBigDecimal("one million two thousand and three"))
            .isEqualByComparingTo(new BigDecimal("1002003"));
        assertThat(WordsToNumber.convert("negative twelve point zero five")).isEqualTo("-12.05");
        assertThat(WordsToNumber.convert("zero")).isEqualTo("0");
        assertThat(WordsToNumber.convert("hundred")).isEqualTo("100");
        assertThat(WordsToNumber.convert("one hundred thousand")).isEqualTo("100000");
        assertThat(WordsToNumber.convert("one hundred and five")).isEqualTo("105");
        assertThat(WordsToNumber.convert("one hundred and five point zero")).isEqualTo("105.0");
        assertThat(WordsToNumber.convert("zero point five")).isEqualTo("0.5");
        assertThat(WordsToNumber.convert("two billion three million four thousand five"))
            .isEqualTo("2003004005");
    }

    @Test
    void rejectsEmptyNullUnknownAndMisplacedWords() {
        assertThatThrownBy(() -> WordsToNumber.convert(null)).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("   ")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one banana")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one point")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("negative negative one")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one hundred hundred")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one thousand million")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one and two")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one point five point six")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one hundred and")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one hundred and five six")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one thousand hundred")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one thousand one thousand")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one zero")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one twenty")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one negative two")).isInstanceOf(WordsToNumberException.class);
        assertThatThrownBy(() -> WordsToNumber.convert("one point")).isInstanceOf(WordsToNumberException.class);
    }
}
