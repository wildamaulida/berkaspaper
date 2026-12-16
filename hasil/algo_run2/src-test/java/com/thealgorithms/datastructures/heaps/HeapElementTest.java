package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HeapElementTest {

    @Test
    void supportsNumericConstructorsAndOptionalInformation() {
        assertThat(new HeapElement(1.5, "double").getKey()).isEqualTo(1.5);
        assertThat(new HeapElement(2, "int").getKey()).isEqualTo(2.0);
        assertThat(new HeapElement(Integer.valueOf(3), "integer").getKey()).isEqualTo(3.0);
        assertThat(new HeapElement(Double.valueOf(4.5), "wrapped").getKey()).isEqualTo(4.5);
        assertThat(new HeapElement(5.5).getKey()).isEqualTo(5.5);
        assertThat(new HeapElement(6).getKey()).isEqualTo(6.0);
        assertThat(new HeapElement(Integer.valueOf(7)).getKey()).isEqualTo(7.0);
        assertThat(new HeapElement(Double.valueOf(8.5)).getKey()).isEqualTo(8.5);

        HeapElement element = new HeapElement(9, "nine");
        assertThat(element.getInfo()).isEqualTo("nine");
        assertThat(element.getValue()).isEqualTo("nine");
        assertThat(new HeapElement(10).getInfo()).isNull();
        assertThat(new HeapElement(11, null).toString()).contains("No additional info");
    }

    @Test
    void comparesKeyAndInformationAndFormatsString() {
        HeapElement first = new HeapElement(12.5, "value");
        HeapElement equivalent = new HeapElement(12.5, "value");

        assertThat(first).isEqualTo(equivalent);
        assertThat(first.hashCode()).isEqualTo(equivalent.hashCode());
        assertThat(first).isNotEqualTo(new HeapElement(12.5, "other"));
        assertThat(first).isNotEqualTo(new HeapElement(13, "value"));
        assertThat(first).isNotEqualTo(null).isNotEqualTo("value");
        assertThat(new HeapElement(15)).isEqualTo(new HeapElement(15));
        assertThat(new HeapElement(15)).isNotEqualTo(new HeapElement(15, "value"));
        assertThat(first.toString()).isEqualTo("Key: 12.5 - value");
        assertThat(new HeapElement(14).toString()).isEqualTo("Key: 14.0 - No additional info");
    }
}
