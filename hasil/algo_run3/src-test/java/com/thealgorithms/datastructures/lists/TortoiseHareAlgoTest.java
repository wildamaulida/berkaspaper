package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TortoiseHareAlgoTest {
    @Test
    void appendsFormatsAndFindsMiddleOfOddAndEvenLists() {
        TortoiseHareAlgo<Integer> list = new TortoiseHareAlgo<>();
        assertThat(list.getMiddle()).isNull();
        assertThat(list.toString()).isEqualTo("[]");
        list.append(1);
        assertThat(list.getMiddle()).isEqualTo(1);
        list.append(2);
        assertThat(list.getMiddle()).isEqualTo(2);
        list.append(3);
        list.append(4);
        list.append(5);
        assertThat(list.toString()).isEqualTo("[1, 2, 3, 4, 5]");
        assertThat(list.getMiddle()).isEqualTo(3);
    }
}
