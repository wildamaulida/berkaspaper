package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AffineConverterTest {
    @Test
    void convertsInvertsAndComposesAffineFunctions() {
        AffineConverter converter = new AffineConverter(2, 3);
        assertThat(converter.convert(4)).isEqualTo(11);
        assertThat(converter.invert().convert(11)).isEqualTo(4);
        assertThat(converter.compose(new AffineConverter(3, 5)).convert(2)).isEqualTo(25);
    }

    @Test
    void rejectsNanParameters() {
        assertThatIllegalArgumentException().isThrownBy(() -> new AffineConverter(Double.NaN, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> new AffineConverter(1, Double.NaN));
    }

    @Test
    void inversionRequiresNonzeroSlope() {
        assertThatThrownBy(() -> new AffineConverter(0, 4).invert()).isInstanceOf(AssertionError.class);
    }
}
