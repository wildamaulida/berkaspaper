package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class TortoiseHareAlgoTest {
    @Test
    void shouldReturnNullMiddleAndFormattedValuesForEmptyAndPopulatedLists() {
        TortoiseHareAlgo<Integer> empty = new TortoiseHareAlgo<>();
        assertThat(empty.getMiddle()).isNull();
        assertThat(empty.toString()).isEqualTo("[]");

        TortoiseHareAlgo<Integer> list = new TortoiseHareAlgo<>();
        list.append(1);
        list.append(2);
        list.append(3);
        list.append(4);
        assertThat(list.getMiddle()).isEqualTo(3);
        assertThat(list.toString()).isEqualTo("[1, 2, 3, 4]");
    }

    @Test
    void shouldReturnFirstMiddleForOddAndOnlyValueForSingleList() {
        TortoiseHareAlgo<String> list = new TortoiseHareAlgo<>();
        list.append("a");
        list.append("b");
        list.append("c");
        assertThat(list.getMiddle()).isEqualTo("b");

        TortoiseHareAlgo<String> single = new TortoiseHareAlgo<>();
        single.append("only");
        assertThat(single.getMiddle()).isEqualTo("only");
    }
}
