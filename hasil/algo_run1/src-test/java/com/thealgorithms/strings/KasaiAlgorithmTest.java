package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class KasaiAlgorithmTest {
    @Test
    void computesLcpArrayForSuffixOrder() {
        assertThat(KasaiAlgorithm.kasai("banana", new int[] {5, 3, 1, 0, 4, 2}))
            .containsExactly(1, 3, 0, 0, 2, 0);
        assertThat(KasaiAlgorithm.kasai("", new int[0])).isEmpty();
    }

    @Test
    void rejectsNullMismatchedAndOutOfBoundsInputs() {
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai(null, new int[0]));
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai("a", new int[0]));
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai("a", new int[] {1}));
    }
}
