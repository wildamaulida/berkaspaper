package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DecimalToBinaryTest {

    @Test
    void decimalConversionsAgreeForRepresentativeValues() {
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(10)).isEqualTo(1010);
        assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(10)).isEqualTo(1010);
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(1)).isEqualTo(1);
        assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(0)).isZero();
    }
}
