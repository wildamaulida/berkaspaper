package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class TopKFrequentWordsTest {
    @Test
    void ranksByFrequencyThenNaturalOrderAndCapsRequestedK() {
        String[] words = {"i", "love", "leetcode", "i", "love", "coding"};
        assertThat(TopKFrequentWords.findTopKFrequentWords(words, 2)).containsExactly("i", "love");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"b", "a", "c"}, 2))
            .containsExactly("a", "b");
        assertThat(TopKFrequentWords.findTopKFrequentWords(words, 20))
            .containsExactly("i", "love", "coding", "leetcode");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[0], 3)).isEqualTo(List.of());
        assertThat(TopKFrequentWords.findTopKFrequentWords(words, 0)).isEmpty();
    }

    @Test
    void invalidArgumentsHaveExactMessages() {
        assertThatThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(null, 1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input words array cannot be null.");
        assertThatThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[0], -1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("k cannot be negative.");
        assertThatThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[] {"a", null}, 1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input words cannot contain null values.");
    }
}
