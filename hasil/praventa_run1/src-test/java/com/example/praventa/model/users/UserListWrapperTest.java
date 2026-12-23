package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class UserListWrapperTest {

    @Test
    void shouldStartEmptyAndSupportUserLookups() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();
        User first = new User(1, "first", "first@example.test", "user", null, null);
        User second = new User(2, "second", "second@example.test", "user", null, null);
        wrapper.setUsers(List.of(first, second));

        // Act
        User byId = wrapper.getUserById(2);
        User byUsername = wrapper.getUserByUsername("first");

        // Assert
        assertThat(wrapper.getUsers()).containsExactly(first, second);
        assertThat(byId).isSameAs(second);
        assertThat(byUsername).isSameAs(first);
        assertThat(wrapper.getUserById(99)).isNull();
        assertThat(wrapper.getUserByUsername("missing")).isNull();
        assertThat(wrapper.getUserByUsername(null)).isNull();
    }

    @Test
    void shouldReplaceOnlySupportedFieldsOfMatchingUsername() {
        // Arrange
        User existing = new User(1, "same", "old@example.test", "user", null, null);
        existing.setRecommendation("lama");
        existing.setPersonalData(new PersonalData());
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));
        User update = new User(99, "same", "new@example.test", "admin", null, null);
        update.setRecommendation("baru");
        update.setLifestyleData(new LifestyleData());

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertThat(wrapper.getUsers()).containsExactly(existing);
        assertThat(existing.getId()).isEqualTo(1);
        assertThat(existing.getEmail()).isEqualTo("old@example.test");
        assertThat(existing.getRole()).isEqualTo("user");
        assertThat(existing.getPersonalData()).isNotNull();
        assertThat(existing.getLifestyleData()).isSameAs(update.getLifestyleData());
        assertThat(existing.getRecommendation()).isEqualTo("baru");
    }

    @Test
    void shouldAppendUserWhenUsernameDoesNotExist() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();
        User newUser = new User(3, "new", "new@example.test", "user", null, null);

        // Act
        wrapper.replaceUser(newUser);

        // Assert
        assertThat(wrapper.getUsers()).containsExactly(newUser);
        assertThat(wrapper.getUserById(3)).isSameAs(newUser);
    }

    @Test
    void shouldAppendUserWhenExistingUsersHaveDifferentUsernames() {
        // Arrange
        User existing = new User(1, "existing", "existing@example.test", "user", null, null);
        User added = new User(2, "added", "added@example.test", "user", null, null);
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));

        // Act
        wrapper.replaceUser(added);

        // Assert
        assertThat(wrapper.getUsers()).containsExactly(existing, added);
    }

    @Test
    void shouldIgnoreNullUserOrUpdateWithoutUsername() {
        // Arrange
        User existing = new User(1, "existing", "existing@example.test", "user", null, null);
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));
        User unnamedUpdate = new User();

        // Act
        wrapper.replaceUser(null);
        wrapper.replaceUser(unnamedUpdate);

        // Assert
        assertThat(wrapper.getUsers()).containsExactly(existing);
    }

    @Test
    void shouldKeepExistingOptionalValuesWhenUpdateOmitsThem() {
        // Arrange
        LifestyleData lifestyle = new LifestyleData();
        lifestyle.setDrinkType("Air putih");
        FamilyDiseaseHistory history = history("Ibu", "Hipertensi");
        User existing = new User(1, "same", "same@example.test", "user", null, null);
        existing.setLifestyleData(lifestyle);
        existing.setRecommendation("tetap");
        existing.setFamilyDiseaseHistoryList(new ArrayList<>(List.of(history)));
        User update = new User(2, "same", "new@example.test", "admin", null, null);
        update.setFamilyDiseaseHistoryList(List.of());
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertThat(existing.getLifestyleData()).isSameAs(lifestyle);
        assertThat(existing.getRecommendation()).isEqualTo("tetap");
        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(history);
    }

    @Test
    void shouldInitializeHistoryListAndAppendNewHistoryWhenNoneExists() {
        // Arrange
        User existing = new User(1, "same", "same@example.test", "user", null, null);
        FamilyDiseaseHistory addedHistory = history("Ayah", "Diabetes");
        User update = new User(2, "same", "same@example.test", "user", null, null);
        update.setFamilyDiseaseHistoryList(List.of(addedHistory));
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(addedHistory);
    }

    @Test
    void shouldAppendHistoryNotAlreadyInExistingList() {
        // Arrange
        FamilyDiseaseHistory existingHistory = history("Ibu", "Hipertensi");
        FamilyDiseaseHistory addedHistory = history("Ayah", "Diabetes");
        User existing = new User(1, "same", "same@example.test", "user", null, null);
        existing.setFamilyDiseaseHistoryList(new ArrayList<>(List.of(existingHistory)));
        User update = new User(2, "same", "same@example.test", "user", null, null);
        update.setFamilyDiseaseHistoryList(List.of(addedHistory));
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(existingHistory, addedHistory);
    }

    @Test
    void shouldNotAppendTheSameHistoryObjectTwice() {
        // Arrange
        FamilyDiseaseHistory history = history("Ibu", "Hipertensi");
        User existing = new User(1, "same", "same@example.test", "user", null, null);
        existing.setFamilyDiseaseHistoryList(new java.util.ArrayList<>(List.of(history)));
        User update = new User(2, "same", "same@example.test", "user", null, null);
        update.setFamilyDiseaseHistoryList(List.of(history));
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(history);
    }

    @Test
    @Tag("suspected-bug")
    void shouldNotAppendHistoryWithDuplicateValues() {
        // Arrange
        FamilyDiseaseHistory existingHistory = history("Ibu", "Hipertensi");
        FamilyDiseaseHistory duplicateHistory = history("Ibu", "Hipertensi");
        User existing = new User(1, "same", "same@example.test", "user", null, null);
        existing.setFamilyDiseaseHistoryList(new java.util.ArrayList<>(List.of(existingHistory)));
        User update = new User(2, "same", "same@example.test", "user", null, null);
        update.setFamilyDiseaseHistoryList(List.of(duplicateHistory));
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(existing)));

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertThat(existing.getFamilyDiseaseHistoryList()).containsExactly(existingHistory);
    }

    private FamilyDiseaseHistory history(String relation, String disease) {
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        history.setRelation(relation);
        history.setDiseaseName(disease);
        return history;
    }
}
