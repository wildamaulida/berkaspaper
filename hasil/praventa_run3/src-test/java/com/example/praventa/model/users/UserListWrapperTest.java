package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class UserListWrapperTest {

    @Test
    void shouldStartWithAnEmptyUserListAndExposeReplacementList() {
        UserListWrapper wrapper = new UserListWrapper();
        List<User> users = new ArrayList<>(List.of(new User(1, "andi", null, null, null, null)));

        assertThat(wrapper.getUsers()).isEmpty();
        wrapper.setUsers(users);

        assertThat(wrapper.getUsers()).isSameAs(users);
    }

    @Test
    void shouldIgnoreNullOrNamelessUpdate() {
        User existing = new User(1, "andi", null, null, null, null);
        UserListWrapper wrapper = wrapperWith(existing);

        wrapper.replaceUser(null);
        User nameless = new User();
        wrapper.replaceUser(nameless);

        assertThat(wrapper.getUsers()).containsExactly(existing);
    }

    @Test
    void shouldAppendUserWhenUsernameDoesNotAlreadyExist() {
        UserListWrapper wrapper = new UserListWrapper();
        User newUser = new User(2, "budi", null, null, null, null);

        wrapper.replaceUser(newUser);

        assertThat(wrapper.getUsers()).containsExactly(newUser);
    }

    @Test
    void shouldMergeAllowedFieldsAndAddOnlyNewHistoryObjects() {
        FamilyDiseaseHistory existingHistory = new FamilyDiseaseHistory();
        User existing = new User(1, "andi", "old@example.test", "user", null, null);
        existing.setFamilyDiseaseHistoryList(new ArrayList<>(List.of(existingHistory)));
        UserListWrapper wrapper = wrapperWith(existing);
        LifestyleData lifestyle = new LifestyleData();
        FamilyDiseaseHistory newHistory = new FamilyDiseaseHistory();
        User update = new User(99, "andi", "new@example.test", "admin", "new.png", "0812");
        update.setLifestyleData(lifestyle);
        update.setRecommendation("Rekomendasi Makan\n- Buah");
        update.setFamilyDiseaseHistoryList(List.of(existingHistory, newHistory));

        wrapper.replaceUser(update);

        assertThat(wrapper.getUsers()).containsExactly(existing);
        assertThat(existing.getLifestyleData()).isSameAs(lifestyle);
        assertThat(existing.getRecommendation()).isEqualTo("Rekomendasi Makan\n- Buah");
        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(existingHistory, newHistory);
        assertThat(existing.getEmail()).isEqualTo("old@example.test");
        assertThat(existing.getRole()).isEqualTo("user");
    }

    @Test
    void shouldPreserveExistingFieldsWhenOptionalUpdateFieldsAreNull() {
        User existing = new User(1, "andi", null, null, null, null);
        LifestyleData lifestyle = new LifestyleData();
        existing.setLifestyleData(lifestyle);
        existing.setRecommendation("sebelumnya");
        UserListWrapper wrapper = wrapperWith(existing);

        wrapper.replaceUser(new User(2, "andi", null, null, null, null));

        assertThat(existing.getLifestyleData()).isSameAs(lifestyle);
        assertThat(existing.getRecommendation()).isEqualTo("sebelumnya");
        assertThat(existing.getFamilyDiseaseHistoryList()).isNull();
    }

    @Test
    void shouldPreserveExistingHistoryWhenUpdateHistoryIsEmpty() {
        FamilyDiseaseHistory existingHistory = new FamilyDiseaseHistory();
        User existing = new User(1, "andi", null, null, null, null);
        existing.setFamilyDiseaseHistoryList(new ArrayList<>(List.of(existingHistory)));
        User update = new User();
        update.setUsername("andi");
        update.setFamilyDiseaseHistoryList(List.of());
        UserListWrapper wrapper = wrapperWith(existing);

        wrapper.replaceUser(update);

        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(existingHistory);
    }

    @Test
    void shouldInitializeHistoryWhenMatchedUserHasNoExistingHistory() {
        User existing = new User(1, "andi", null, null, null, null);
        UserListWrapper wrapper = wrapperWith(existing);
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        User update = new User();
        update.setUsername("andi");
        update.setFamilyDiseaseHistoryList(List.of(history));

        wrapper.replaceUser(update);

        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(history);
    }

    @Test
    void shouldLookUpUsersByIdAndUsername() {
        User existing = new User(8, "citra", null, null, null, null);
        UserListWrapper wrapper = wrapperWith(existing);

        assertThat(wrapper.getUserById(8)).isSameAs(existing);
        assertThat(wrapper.getUserById(-1)).isNull();
        assertThat(wrapper.getUserByUsername("citra")).isSameAs(existing);
        assertThat(wrapper.getUserByUsername("missing")).isNull();
        assertThat(wrapper.getUserByUsername(null)).isNull();
    }

    private UserListWrapper wrapperWith(User user) {
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(user)));
        return wrapper;
    }
}
