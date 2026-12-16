package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TortoiseHareAlgoTest {
    @Test
    void appendsAndReportsTheSecondMiddleForEvenLength() {
        TortoiseHareAlgo<Integer> list = new TortoiseHareAlgo<>();
        assertThat(list.getMiddle()).isNull();
        assertThat(list.toString()).isEqualTo("[]");

        list.append(1);
        assertThat(list.getMiddle()).isEqualTo(1);
        list.append(2);
        list.append(3);
        list.append(4);
        assertThat(list.getMiddle()).isEqualTo(3);
        assertThat(list.toString()).isEqualTo("[1, 2, 3, 4]");
    }
}
