package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.times;

import App.DataStorage;
import App.SessionManager;
import App.User;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class UserServiceTest {

    @Test
    void shouldInitializeTheSingletonWhenNoInstanceExists() throws ReflectiveOperationException {
        Field instanceField = UserService.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        Object existing = instanceField.get(null);
        try {
            instanceField.set(null, null);

            UserService initialized = UserService.getInstance();

            assertThat(initialized).isNotNull();
            assertThat(UserService.getInstance()).isSameAs(initialized);
        } finally {
            instanceField.set(null, existing);
        }
    }

    @Test
    void shouldRegisterUserAndPersistTheNewAccount() throws IOException {
        UserService userService = UserService.getInstance();
        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(new ArrayList<>());

            User registered = userService.registerUser("Ayu", "ayu@example.test", "secret");

            assertThat(registered.getUsername()).isEqualTo("Ayu");
            assertThat(registered.getEmail()).isEqualTo("ayu@example.test");
            assertThat(registered.getPassword()).isEqualTo("secret");
            assertThat(registered.getProfileImagePath()).isEqualTo("assets/profile.jpg");
            storage.verify(() -> DataStorage.saveUsers(argThat(users ->
                    users.size() == 1
                            && users.get(0).getEmail().equals("ayu@example.test")
                            && users.get(0).getProfileImagePath().equals("assets/profile.jpg"))), times(1));
        }
    }

    @Test
    void shouldRejectAnEmailThatDiffersOnlyByCase() throws IOException {
        UserService userService = UserService.getInstance();
        ArrayList<User> existingUsers = new ArrayList<>();
        existingUsers.add(new User("Ayu", "Ayu@Example.test", "secret"));

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(existingUsers);

            assertThatThrownBy(() -> userService.registerUser("Other", "ayu@example.test", "secret"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Email sudah terdaftar");
            storage.verify(DataStorage::loadUsers);
            storage.verifyNoMoreInteractions();
        }
    }

    @Test
    void shouldAppendANewAccountWhenExistingEmailsDiffer() throws IOException {
        UserService userService = UserService.getInstance();
        ArrayList<User> existingUsers = new ArrayList<>();
        existingUsers.add(new User("Other", "other@example.test", "secret"));

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(existingUsers);

            User registered = userService.registerUser("Ayu", "ayu@example.test", "secret");

            assertThat(existingUsers).containsExactly(existingUsers.get(0), registered);
            assertThat(existingUsers.get(0).getEmail()).isEqualTo("other@example.test");
            storage.verify(() -> DataStorage.saveUsers(existingUsers));
        }
    }

    @Test
    void shouldPropagateStorageFailuresWhenRegistering() throws IOException {
        UserService userService = UserService.getInstance();
        IOException failure = new IOException("read failed");

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenThrow(failure);

            assertThatThrownBy(() -> userService.registerUser("Ayu", "ayu@example.test", "secret"))
                    .isSameAs(failure);
            storage.verify(DataStorage::loadUsers);
        }
    }

    @Test
    void shouldPropagateSaveFailuresWhenRegistering() throws IOException {
        UserService userService = UserService.getInstance();
        ArrayList<User> users = new ArrayList<>();
        IOException failure = new IOException("write failed");

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(users);
            storage.when(() -> DataStorage.saveUsers(users)).thenThrow(failure);

            assertThatThrownBy(() -> userService.registerUser("Ayu", "ayu@example.test", "secret"))
                    .isSameAs(failure);
        }
    }

    @Test
    void shouldReplaceTheMatchingUserAndUpdateTheSessionWithACopy() throws IOException {
        UserService userService = UserService.getInstance();
        SessionManager sessionManager = SessionManager.getInstance();
        sessionManager.clearSession();
        User oldUser = new User("Ayu", "ayu@example.test", "old");
        oldUser.setId("user-1");
        User updatedUser = new User("Ayu Updated", "ayu@example.test", "new");
        updatedUser.setId("user-1");
        ArrayList<User> users = new ArrayList<>();
        users.add(oldUser);

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(users);

            userService.updateUser(updatedUser);

            assertThat(users).containsExactly(updatedUser);
            assertThat(sessionManager.getCurrentUser()).isNotSameAs(updatedUser);
            assertThat(sessionManager.getCurrentUser().getUsername()).isEqualTo("Ayu Updated");
            assertThat(sessionManager.getCurrentUser().getId()).isEqualTo("user-1");
            storage.verify(() -> DataStorage.saveUsers(users));
        } finally {
            sessionManager.clearSession();
        }
    }

    @Test
    void shouldSaveUnmatchedUserWithoutAddingItToTheStoredList() throws IOException {
        UserService userService = UserService.getInstance();
        SessionManager.getInstance().clearSession();
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("Other", "other@example.test", "secret"));
        User updatedUser = new User("Ayu", "ayu@example.test", "new");

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(users);

            userService.updateUser(updatedUser);

            assertThat(users).hasSize(1);
            assertThat(users.get(0).getEmail()).isEqualTo("other@example.test");
            assertThat(SessionManager.getInstance().getCurrentUser().getEmail()).isEqualTo("ayu@example.test");
            storage.verify(() -> DataStorage.saveUsers(users));
        } finally {
            SessionManager.getInstance().clearSession();
        }
    }

    @Test
    void shouldPropagateStorageFailuresWhenUpdating() throws IOException {
        UserService userService = UserService.getInstance();
        IOException failure = new IOException("write failed");
        User user = new User("Ayu", "ayu@example.test", "secret");

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenThrow(failure);

            assertThatThrownBy(() -> userService.updateUser(user)).isSameAs(failure);
        } finally {
            SessionManager.getInstance().clearSession();
        }
    }

    @Test
    void shouldPropagateSaveFailuresWhenUpdating() throws IOException {
        UserService userService = UserService.getInstance();
        SessionManager.getInstance().clearSession();
        ArrayList<User> users = new ArrayList<>();
        User user = new User("Ayu", "ayu@example.test", "secret");
        IOException failure = new IOException("write failed");

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(users);
            storage.when(() -> DataStorage.saveUsers(users)).thenThrow(failure);

            assertThatThrownBy(() -> userService.updateUser(user)).isSameAs(failure);
        } finally {
            SessionManager.getInstance().clearSession();
        }
    }
}
