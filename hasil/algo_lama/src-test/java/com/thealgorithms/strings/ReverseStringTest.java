package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ReverseStringTest {
    @Test
    void coversAllReverseImplementationsForAsciiAndBoundaryLengths() {
        assertThat(ReverseString.reverse("")).isEmpty();
        assertThat(ReverseString.reverse2(null)).isNull();
        assertThat(ReverseString.reverse("a")).isEqualTo("a");
        assertThat(ReverseString.reverse2("ab")).isEqualTo("ba");
        assertThat(ReverseString.reverse3("abc")).isEqualTo("cba");
        assertThat(ReverseString.reverseStringUsingStack("abc")).isEqualTo("cba");
        assertThat(ReverseString.reverseStringUsingRecursion("abc")).isEqualTo("cba");
        assertThat(ReverseString.reverseStringUsingStack("")).isEmpty();
        assertThat(ReverseString.reverse2("")).isEmpty();
        assertThat(ReverseString.reverse3("")).isEmpty();
    }

    @Test
    void stackNullFailureHasExactContractAndOtherNullsFailNaturally() {
        assertThatThrownBy(() -> ReverseString.reverseStringUsingStack(null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input string cannot be null");
        assertThatThrownBy(() -> ReverseString.reverse(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> ReverseString.reverse3(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> ReverseString.reverseStringUsingRecursion(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @Tag("suspected-bug")
    void allImplementationsShouldReverseSupplementaryCharactersAsCodePoints() {
        String input = "😀a";
        String expected = "a😀";
        assertThat(ReverseString.reverse(input)).isEqualTo(expected);
        assertThat(ReverseString.reverse2(input)).isEqualTo(expected);
        assertThat(ReverseString.reverse3(input)).isEqualTo(expected);
        assertThat(ReverseString.reverseStringUsingStack(input)).isEqualTo(expected);
        assertThat(ReverseString.reverseStringUsingRecursion(input)).isEqualTo(expected);
    }
}
