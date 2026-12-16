package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class TopKFrequentWordsTest {

    @Test
    void ranksByFrequencyThenAlphabeticallyAndCapsAtDistinctWordCount() {
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"i", "love", "leetcode", "i", "love", "coding"}, 2))
            .containsExactly("i", "love");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"b", "a", "c"}, 8)).containsExactly("a", "b", "c");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"a"}, 0)).isEqualTo(List.of());
    }

    @Test
    void rejectsNegativeKNullArrayAndNullElements() {
        assertThatThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[0], -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[] {null}, 1)).isInstanceOf(IllegalArgumentException.class);
    }
}
