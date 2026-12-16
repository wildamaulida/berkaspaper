package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class AnyBaseToAnyBaseTest {

    @Test
    void validatesDigitsAndConvertsBetweenBases() {
        assertThat(AnyBaseToAnyBase.validForBase("10101", 2)).isTrue();
        assertThat(AnyBaseToAnyBase.validForBase("1A", 16)).isTrue();
        assertThat(AnyBaseToAnyBase.validForBase("102", 2)).isFalse();
        assertThat(AnyBaseToAnyBase.validForBase("1a", 16)).isFalse();
        assertThat(AnyBaseToAnyBase.base2base("1A", 16, 10)).isEqualTo("26");
        assertThat(AnyBaseToAnyBase.base2base("10101", 2, 16)).isEqualTo("15");
        assertThat(AnyBaseToAnyBase.base2base("FF", 16, 16)).isEqualTo("FF");
        assertThat(AnyBaseToAnyBase.base2base("0", 10, 2)).isEqualTo("0");
    }
}
