package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class UserListWrapperTest {

    @Test
    void shouldInitializeAndReplaceUserList() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();
        List<User> users = new ArrayList<>();

        // Act
        wrapper.setUsers(users);

        // Assert
        assertSame(users, wrapper.getUsers());
    }

    @Test
    void shouldFindUserByIdAndUsernameOrReturnNull() {
        // Arrange
        User expected = new User(12, "nara", "nara@example.test", "user", null, null);
        UserListWrapper wrapper = wrapperWith(expected);

        // Assert
        assertSame(expected, wrapper.getUserById(12));
        assertNull(wrapper.getUserById(99));
        assertSame(expected, wrapper.getUserByUsername("nara"));
        assertNull(wrapper.getUserByUsername(null));
        assertNull(wrapper.getUserByUsername("missing"));
    }

    @Test
    void shouldReturnNullFromLookupsWhenListIsEmpty() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();

        // Assert
        assertNull(wrapper.getUserById(1));
        assertNull(wrapper.getUserByUsername("missing"));
    }

    @Test
    void shouldIgnoreNullOrUnidentifiableReplacement() {
        // Arrange
        User existing = new User(1, "nara", "nara@example.test", "user", null, null);
        UserListWrapper wrapper = wrapperWith(existing);
        User withoutUsername = new User();

        // Act
        wrapper.replaceUser(null);
        wrapper.replaceUser(withoutUsername);

        // Assert
        assertEquals(1, wrapper.getUsers().size());
        assertSame(existing, wrapper.getUsers().get(0));
    }

    @Test
    void shouldUpdateOnlyAllowedFieldsAndMergeNewFamilyHistory() {
        // Arrange
        User existing = new User(1, "nara", "old@example.test", "user", null, "old-phone");
        existing.setPassword("keep-password");
        existing.setProfilePicture("old.png");
        FamilyDiseaseHistory shared = new FamilyDiseaseHistory();
        FamilyDiseaseHistory added = new FamilyDiseaseHistory();
        existing.setFamilyDiseaseHistoryList(new ArrayList<>(List.of(shared)));
        User updated = new User();
        updated.setUsername("nara");
        updated.setEmail("new@example.test");
        updated.setRecommendation("new recommendation");
        updated.setLifestyleData(new LifestyleData());
        updated.setFamilyDiseaseHistoryList(List.of(shared, added));
        UserListWrapper wrapper = wrapperWith(existing);

        // Act
        wrapper.replaceUser(updated);

        // Assert
        assertEquals(1, wrapper.getUsers().size());
        assertSame(existing, wrapper.getUsers().get(0));
        assertEquals("old@example.test", existing.getEmail());
        assertEquals("keep-password", existing.getPassword());
        assertEquals("old.png", existing.getProfilePicture());
        assertEquals("new recommendation", existing.getRecommendation());
        assertSame(updated.getLifestyleData(), existing.getLifestyleData());
        assertEquals(2, existing.getFamilyDiseaseHistoryList().size());
        assertSame(shared, existing.getFamilyDiseaseHistoryList().get(0));
        assertSame(added, existing.getFamilyDiseaseHistoryList().get(1));
    }

    @Test
    void shouldAddReplacementWhenUsernameDoesNotExist() {
        // Arrange
        UserListWrapper wrapper = new UserListWrapper();
        User newUser = new User(3, "new-user", "new@example.test", "user", null, null);

        // Act
        wrapper.replaceUser(newUser);

        // Assert
        assertEquals(List.of(newUser), wrapper.getUsers());
    }

    @Test
    void shouldAppendReplacementAfterUsernameDoesNotMatchExistingUsers() {
        // Arrange
        User existing = new User(1, "existing", "existing@example.test", "user", null, null);
        User newUser = new User(2, "new-user", "new@example.test", "user", null, null);
        UserListWrapper wrapper = wrapperWith(existing);

        // Act
        wrapper.replaceUser(newUser);

        // Assert
        assertEquals(List.of(existing, newUser), wrapper.getUsers());
    }

    @Test
    void shouldPreserveOptionalValuesWhenUpdateHasNoneOrEmptyFamilyHistory() {
        // Arrange
        User existing = new User(1, "nara", "nara@example.test", "user", null, null);
        LifestyleData lifestyle = new LifestyleData();
        existing.setLifestyleData(lifestyle);
        existing.setRecommendation("existing recommendation");
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        existing.setFamilyDiseaseHistoryList(new ArrayList<>(List.of(history)));
        User updateWithNulls = new User();
        updateWithNulls.setUsername("nara");
        User updateWithEmptyHistory = new User();
        updateWithEmptyHistory.setUsername("nara");
        updateWithEmptyHistory.setFamilyDiseaseHistoryList(List.of());
        UserListWrapper wrapper = wrapperWith(existing);

        // Act
        wrapper.replaceUser(updateWithNulls);
        wrapper.replaceUser(updateWithEmptyHistory);

        // Assert
        assertSame(lifestyle, existing.getLifestyleData());
        assertEquals("existing recommendation", existing.getRecommendation());
        assertEquals(List.of(history), existing.getFamilyDiseaseHistoryList());
    }

    @Test
    void shouldInitializeFamilyHistoryWhenExistingUserHasNoHistoryList() {
        // Arrange
        User existing = new User(1, "nara", "nara@example.test", "user", null, null);
        User update = new User();
        update.setUsername("nara");
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        update.setFamilyDiseaseHistoryList(List.of(history));
        UserListWrapper wrapper = wrapperWith(existing);

        // Act
        wrapper.replaceUser(update);

        // Assert
        assertEquals(List.of(history), existing.getFamilyDiseaseHistoryList());
    }

    private static UserListWrapper wrapperWith(User user) {
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(List.of(user)));
        return wrapper;
    }
}
