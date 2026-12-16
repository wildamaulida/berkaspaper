package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class TopKFrequentWordsTest {
    @Test
    void ranksByFrequencyThenLexicographicallyAndLimitsResults() {
        assertThat(TopKFrequentWords.findTopKFrequentWords(
            new String[] {"i", "love", "leetcode", "i", "love", "coding"}, 2))
            .containsExactly("i", "love");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"b", "a", "c"}, 2))
            .containsExactly("a", "b");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"x"}, 4)).containsExactly("x");
    }

    @Test
    void handlesEmptyRequestAndRejectsInvalidInputs() {
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[0], 1)).isEqualTo(List.of());
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"x"}, 0)).isEqualTo(List.of());
        assertThatIllegalArgumentException().isThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(null, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[0], -1));
        assertThatIllegalArgumentException().isThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[] {"x", null}, 1));
    }
}
