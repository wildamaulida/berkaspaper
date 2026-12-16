package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class ReverseStringTest {
    @Test
    void allImplementationsReverseAndPreserveEmptyStrings() {
        assertThat(ReverseString.reverse("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverse2("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverse3("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverseStringUsingStack("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverseStringUsingRecursion("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverse2(null)).isNull();
        assertThat(ReverseString.reverse2("")).isEmpty();
        assertThat(ReverseString.reverseStringUsingStack("")).isEmpty();
        assertThat(ReverseString.reverseStringUsingRecursion("")).isEmpty();
    }

    @Test
    void stackVariantRejectsNull() {
        assertThatIllegalArgumentException().isThrownBy(() -> ReverseString.reverseStringUsingStack(null));
    }
}
