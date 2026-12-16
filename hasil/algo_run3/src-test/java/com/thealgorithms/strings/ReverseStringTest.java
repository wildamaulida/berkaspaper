package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ReverseStringTest {

    @Test
    void allImplementationsReverseCharacters() {
        assertThat(ReverseString.reverse("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverse2("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverse3("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverseStringUsingStack("stressed")).isEqualTo("desserts");
        assertThat(ReverseString.reverseStringUsingRecursion("stressed")).isEqualTo("desserts");
    }

    @Test
    void preservesEmptyInputAndDocumentsNullHandling() {
        assertThat(ReverseString.reverse2(null)).isNull();
        assertThat(ReverseString.reverseStringUsingStack("")).isEmpty();
        assertThatThrownBy(() -> ReverseString.reverseStringUsingStack(null)).isInstanceOf(IllegalArgumentException.class);
    }
}
