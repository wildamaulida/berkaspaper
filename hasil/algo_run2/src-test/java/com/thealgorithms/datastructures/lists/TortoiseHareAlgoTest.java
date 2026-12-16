package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TortoiseHareAlgoTest {
    @Test
    void appendsValuesAndFindsSecondMiddleForEvenLength() {
        TortoiseHareAlgo<Integer> list = new TortoiseHareAlgo<>();
        assertThat(list.toString()).isEqualTo("[]");
        assertThat(list.getMiddle()).isNull();
        list.append(2);
        assertThat(list.getMiddle()).isEqualTo(2);
        list.append(4);
        list.append(6);
        list.append(8);
        assertThat(list.toString()).isEqualTo("[2, 4, 6, 8]");
        assertThat(list.getMiddle()).isEqualTo(6);
        list.append(10);
        assertThat(list.getMiddle()).isEqualTo(6);
        assertThat(list.toString()).isEqualTo("[2, 4, 6, 8, 10]");
    }
}
