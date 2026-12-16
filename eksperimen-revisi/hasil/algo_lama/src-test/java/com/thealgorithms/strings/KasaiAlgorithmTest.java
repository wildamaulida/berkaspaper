package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class KasaiAlgorithmTest {
    @Test
    void buildsExpectedLcpArrayForSortedSuffixes() {
        assertThat(KasaiAlgorithm.kasai("banana", new int[] {5, 3, 1, 0, 4, 2}))
            .containsExactly(1, 3, 0, 0, 2, 0);
        assertThat(KasaiAlgorithm.kasai("", new int[0])).isEmpty();
        assertThat(KasaiAlgorithm.kasai("x", new int[] {0})).containsExactly(0);
        assertThat(KasaiAlgorithm.kasai("😀", new int[] {1, 0})).containsExactly(0, 0);
    }

    @Test
    void validatesNullLengthsAndOutOfBoundsIndicesWithExactMessages() {
        assertThatThrownBy(() -> KasaiAlgorithm.kasai(null, new int[0]))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Text and suffix array must not be null.");
        assertThatThrownBy(() -> KasaiAlgorithm.kasai("a", null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Text and suffix array must not be null.");
        assertThatThrownBy(() -> KasaiAlgorithm.kasai("a", new int[0]))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Suffix array length must match text length.");
        assertThatThrownBy(() -> KasaiAlgorithm.kasai("a", new int[] {1}))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Suffix array contains out-of-bounds index.");
    }
}
