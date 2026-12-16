package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HeapElementTest {
    @Test
    void supportsKeyAndInfoConstructorOverloads() {
        assertThat(new HeapElement(2.5, "double").getKey()).isEqualTo(2.5);
        assertThat(new HeapElement(3, "int").getInfo()).isEqualTo("int");
        assertThat(new HeapElement(Integer.valueOf(4), "integer").getKey()).isEqualTo(4.0);
        assertThat(new HeapElement(Double.valueOf(5.5), "boxed").getKey()).isEqualTo(5.5);
        assertThat(new HeapElement(6).getInfo()).isNull();
        assertThat(new HeapElement(7.5).getKey()).isEqualTo(7.5);
        assertThat(new HeapElement(Integer.valueOf(8)).getKey()).isEqualTo(8.0);
        assertThat(new HeapElement(Double.valueOf(9.5)).getKey()).isEqualTo(9.5);
    }

    @Test
    void exposesValueAndDefinesEqualityHashAndStringRepresentation() {
        HeapElement value = new HeapElement(2, "two");

        assertThat(value.getValue()).isEqualTo("two");
        assertThat(value).isEqualTo(new HeapElement(2.0, "two"));
        assertThat(value).hasSameHashCodeAs(new HeapElement(2, "two"));
        assertThat(value).isNotEqualTo(new HeapElement(2, "other"));
        assertThat(value).isNotEqualTo(new HeapElement(3, "two"));
        assertThat(value).isNotEqualTo(null);
        assertThat(value).isNotEqualTo("two");
        assertThat(value.toString()).isEqualTo("Key: 2.0 - two");
        assertThat(new HeapElement(1).toString()).isEqualTo("Key: 1.0 - No additional info");

        HeapElement withoutInfo = new HeapElement(1);
        assertThat(withoutInfo).isEqualTo(new HeapElement(1));
        assertThat(withoutInfo).hasSameHashCodeAs(new HeapElement(1));
        assertThat(withoutInfo).isNotEqualTo(new HeapElement(1, "value"));
    }
}
