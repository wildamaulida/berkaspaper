package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

class HeapElementTest {
    @Test
    void exposesKeysInformationAndStringRepresentations() {
        HeapElement element = new HeapElement(3.5, "payload");
        assertThat(element.getKey()).isEqualTo(3.5);
        assertThat(element.getInfo()).isEqualTo("payload");
        assertThat(element.getValue()).isEqualTo("payload");
        assertThat(element.toString()).isEqualTo("Key: 3.5 - payload");
        assertThat(new HeapElement(2).toString()).isEqualTo("Key: 2.0 - No additional info");
    }

    @Test
    void acceptsEachSupportedKeyOverloadAndComparesValueAndInfo() {
        assertThat(new HeapElement(1, "x")).isEqualTo(new HeapElement(Integer.valueOf(1), "x"));
        assertThat(new HeapElement(2.5, "x")).isEqualTo(new HeapElement(Double.valueOf(2.5), "x"));
        assertThat(new HeapElement(3)).isEqualTo(new HeapElement(Integer.valueOf(3)));
        assertThat(new HeapElement(4.5)).isEqualTo(new HeapElement(Double.valueOf(4.5)));
        assertThat(new HeapElement(1, "x").hashCode()).isEqualTo(new HeapElement(1, "x").hashCode());
        assertThat(new HeapElement(1, "x")).isNotEqualTo(new HeapElement(1, "y"));
        assertThat(new HeapElement(2, "x")).isNotEqualTo(new HeapElement(1, "x"));
        assertThat(new HeapElement(1, null)).isNotEqualTo(new HeapElement(1, "x"));
        assertThat(new HeapElement(1)).isNotEqualTo("not a heap element");
        assertThat(new HeapElement(1).hashCode()).isEqualTo(31);
    }

    @Test
    @Tag("suspected-bug")
    void getValueShouldReturnNullWhenNoAdditionalInfoWasProvided() {
        HeapElement element = new HeapElement(1);
        assertThatCode(element::getValue).doesNotThrowAnyException();
        assertThat(element.getValue()).isNull();
    }
}
