package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GaleShapleyTest {
    @Test
    void producesStableMatchingForCanonicalPreferences() {
        Map<String, LinkedList<String>> women = preferences("w1", "m2,m1,m3", "w2", "m1,m2,m3", "w3", "m1,m2,m3");
        Map<String, LinkedList<String>> men = preferences(
            "m1", "w1,w2,w3",
            "m2", "w2,w1,w3",
            "m3", "w2,w3,w1");
        Map<String, LinkedList<String>> originalMenPreferences = copy(men);

        Map<String, String> matches = GaleShapley.stableMatch(women, men);

        assertThat(matches).containsEntry("w1", "m1").containsEntry("w2", "m2").containsEntry("w3", "m3");
        assertThat(matches.values()).doesNotHaveDuplicates();
        assertStable(matches, women, originalMenPreferences);
    }

    @Test
    void singletonAndEmptyPreferenceListsAreHandled() {
        assertThat(GaleShapley.stableMatch(preferences("w", "m"), preferences("m", "w"))).containsEntry("w", "m");
        assertThat(GaleShapley.stableMatch(new LinkedHashMap<>(), new LinkedHashMap<>())).isEmpty();
        assertThat(GaleShapley.stableMatch(new LinkedHashMap<>(), preferences("m", ""))).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void preferenceListsShouldRemainUnchanged() {
        Map<String, LinkedList<String>> women = preferences("w", "m");
        Map<String, LinkedList<String>> men = preferences("m", "w");
        GaleShapley.stableMatch(women, men);
        assertThat(women.get("w")).containsExactly("m");
        assertThat(men.get("m")).containsExactly("w");
    }

    @Test
    void nullMenPreferencesThrowExactNullPointerException() {
        assertThatThrownBy(() -> GaleShapley.stableMatch(new LinkedHashMap<>(), null)).isInstanceOf(NullPointerException.class);
    }

    private static Map<String, LinkedList<String>> preferences(String... entries) {
        Map<String, LinkedList<String>> result = new LinkedHashMap<>();
        for (int i = 0; i < entries.length; i += 2) {
            LinkedList<String> values = new LinkedList<>();
            if (!entries[i + 1].isEmpty()) {
                values.addAll(java.util.List.of(entries[i + 1].split(",")));
            }
            result.put(entries[i], values);
        }
        return result;
    }

    private static Map<String, LinkedList<String>> copy(Map<String, LinkedList<String>> source) {
        Map<String, LinkedList<String>> result = new LinkedHashMap<>();
        source.forEach((name, values) -> result.put(name, new LinkedList<>(values)));
        return result;
    }

    private static void assertStable(
        Map<String, String> matches,
        Map<String, LinkedList<String>> womenPreferences,
        Map<String, LinkedList<String>> menPreferences
    ) {
        Map<String, String> partnerOfMan = new HashMap<>();
        matches.forEach((woman, man) -> partnerOfMan.put(man, woman));
        for (Map.Entry<String, String> candidate : partnerOfMan.entrySet()) {
            for (String preferredWoman : menPreferences.get(candidate.getKey())) {
                if (preferredWoman.equals(candidate.getValue())) {
                    break;
                }
                String incumbent = matches.get(preferredWoman);
                if (
                    incumbent != null
                        && womenPreferences.get(preferredWoman).indexOf(candidate.getKey())
                            < womenPreferences.get(preferredWoman).indexOf(incumbent)
                ) {
                    throw new AssertionError("blocking pair: " + candidate.getKey() + " and " + preferredWoman);
                }
            }
        }
    }
}
