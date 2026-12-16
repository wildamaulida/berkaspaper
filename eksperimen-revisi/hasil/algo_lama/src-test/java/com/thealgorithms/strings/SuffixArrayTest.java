package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class SuffixArrayTest {
    @Test
    void sortsSuffixIndicesByTheirSuffixTextForBoundaryAndKnownInputs() {
        assertThat(SuffixArray.buildSuffixArray("")).isEmpty();
        assertThat(SuffixArray.buildSuffixArray("x")).containsExactly(0);
        assertThat(SuffixArray.buildSuffixArray("banana")).containsExactly(5, 3, 1, 0, 4, 2);
        assertThat(SuffixArray.buildSuffixArray("😀a")).containsExactly(2, 0, 1);
        for (String input : new String[] {"aba", "aaaa", "cabca", "🙂x🙂"}) {
            int[] actual = SuffixArray.buildSuffixArray(input);
            int[] expected = java.util.stream.IntStream.range(0, input.length()).boxed()
                .sorted((left, right) -> input.substring(left).compareTo(input.substring(right)))
                .mapToInt(Integer::intValue).toArray();
            assertThat(actual).containsExactly(expected);
        }
    }

    @Test
    void nullThrowsNaturalNullPointerException() {
        assertThatThrownBy(() -> SuffixArray.buildSuffixArray(null)).isInstanceOf(NullPointerException.class);
    }
}
