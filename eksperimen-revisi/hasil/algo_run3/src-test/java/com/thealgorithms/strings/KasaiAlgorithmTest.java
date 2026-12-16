package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class KasaiAlgorithmTest {

    @Test
    void buildsLcpArrayForSuffixArrayOrder() {
        assertThat(KasaiAlgorithm.kasai("banana", new int[] {5, 3, 1, 0, 4, 2})).containsExactly(1, 3, 0, 0, 2, 0);
        assertThat(KasaiAlgorithm.kasai("", new int[0])).isEmpty();
    }

    @Test
    void rejectsNullMismatchedAndOutOfRangeInputs() {
        assertThatThrownBy(() -> KasaiAlgorithm.kasai(null, new int[0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> KasaiAlgorithm.kasai("a", new int[0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> KasaiAlgorithm.kasai("a", new int[] {1})).isInstanceOf(IllegalArgumentException.class);
    }
}
