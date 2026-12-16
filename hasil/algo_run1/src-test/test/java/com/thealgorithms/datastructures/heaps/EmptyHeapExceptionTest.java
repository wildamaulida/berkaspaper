package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EmptyHeapExceptionTest {
    @Test
    void preservesMessageAndOptionalCause() {
        EmptyHeapException plain = new EmptyHeapException("empty heap");
        IllegalStateException cause = new IllegalStateException("cause");
        EmptyHeapException caused = new EmptyHeapException("failed", cause);

        assertThat(plain).hasMessage("empty heap").hasNoCause();
        assertThat(caused).hasMessage("failed").hasCause(cause);
    }
}
