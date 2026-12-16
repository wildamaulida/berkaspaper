package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class HeapElementTest {
    @Test
    void shouldSupportEachKeyConstructorAndOptionalInfo() {
        assertThat(new HeapElement(3).getKey()).isEqualTo(3.0);
        assertThat(new HeapElement(3.5).getKey()).isEqualTo(3.5);
        assertThat(new HeapElement(Integer.valueOf(4)).getKey()).isEqualTo(4.0);
        assertThat(new HeapElement(Double.valueOf(4.5)).getKey()).isEqualTo(4.5);
        assertThat(new HeapElement(5, "int").getInfo()).isEqualTo("int");
        assertThat(new HeapElement(5.5, "double").getInfo()).isEqualTo("double");
        assertThat(new HeapElement(Integer.valueOf(6), "Integer").getInfo()).isEqualTo("Integer");
        assertThat(new HeapElement(Double.valueOf(6.5), "Double").getInfo()).isEqualTo("Double");
    }

    @Test
    void shouldCompareKeyAndInfoAndFormatValues() {
        HeapElement first = new HeapElement(7.5, "item");
        HeapElement equal = new HeapElement(7.5, "item");
        HeapElement differentInfo = new HeapElement(7.5, "other");

        assertThat(first).isEqualTo(equal).hasSameHashCodeAs(equal);
        assertThat(first).isNotEqualTo(differentInfo).isNotEqualTo(null).isNotEqualTo("item");
        assertThat(first.toString()).isEqualTo("Key: 7.5 - item");
        assertThat(new HeapElement(1).toString()).isEqualTo("Key: 1.0 - No additional info");
        assertThat(first.getValue()).isEqualTo("item");
    }

    @Test
    void shouldHandleNullInfoInEqualityAndFailGetValueLikeTheCurrentContract() {
        HeapElement noInfo = new HeapElement(2);
        assertThat(noInfo).isEqualTo(new HeapElement(2, (Object) null));
        assertThat(noInfo.toString()).isEqualTo("Key: 2.0 - No additional info");
        assertThatThrownBy(noInfo::getValue).isInstanceOf(NullPointerException.class);
    }
}
