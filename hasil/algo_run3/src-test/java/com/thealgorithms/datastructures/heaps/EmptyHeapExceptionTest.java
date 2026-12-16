package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EmptyHeapExceptionTest {
    @Test
    void retainsMessageAndOptionalCause() {
        EmptyHeapException plain = new EmptyHeapException("empty");
        IllegalStateException cause = new IllegalStateException("cause");
        EmptyHeapException caused = new EmptyHeapException("failed", cause);

        assertThat(plain).hasMessage("empty").hasNoCause();
        assertThat(caused).hasMessage("failed");
        assertThat(caused.getCause()).isSameAs(cause);
    }
}
