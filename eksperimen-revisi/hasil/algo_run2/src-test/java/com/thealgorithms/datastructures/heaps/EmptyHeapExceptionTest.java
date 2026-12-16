package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EmptyHeapExceptionTest {

    @Test
    void preservesMessageAndOptionalCause() {
        EmptyHeapException withoutCause = new EmptyHeapException("empty");
        IllegalStateException cause = new IllegalStateException("cause");
        EmptyHeapException withCause = new EmptyHeapException("failed", cause);

        assertThat(withoutCause).hasMessage("empty");
        assertThat(withoutCause.getCause()).isNull();
        assertThat(withCause).hasMessage("failed");
        assertThat(withCause.getCause()).isSameAs(cause);
    }
}
