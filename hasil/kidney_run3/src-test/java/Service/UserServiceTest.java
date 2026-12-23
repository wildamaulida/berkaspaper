package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import App.SessionManager;
import App.User;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;

@ResourceLock("src/database/users.xml")
class UserServiceTest extends UserFileTestSupport {

    private final UserService service = UserService.getInstance();

    @AfterEach
    void clearSession() {
        SessionManager.getInstance().clearSession();
    }

    @Test
    void shouldReturnSingletonInstance() {
        // Act / Assert
        assertThat(UserService.getInstance()).isSameAs(service);
    }

    @Test
    void shouldCreateAndCacheInstance_whenSingletonHasNotBeenInitialized() throws ReflectiveOperationException {
        // Arrange
        Field instanceField = UserService.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        UserService originalInstance = (UserService) instanceField.get(null);
        instanceField.set(null, null);

        try {
            // Act
            UserService created = UserService.getInstance();

            // Assert
            assertThat(created).isNotNull();
            assertThat(UserService.getInstance()).isSameAs(created);
        } finally {
            instanceField.set(null, originalInstance);
        }
    }

    @Test
    void shouldRegisterAndPersistNewUserWithDefaultProfileImage() throws IOException {
        // Arrange
        storeUsers();

        // Act
        User registered = service.registerUser("Ayu", "ayu@example.test", "secret");

        // Assert
        assertThat(registered.getUsername()).isEqualTo("Ayu");
        assertThat(registered.getEmail()).isEqualTo("ayu@example.test");
        assertThat(registered.getPassword()).isEqualTo("secret");
        assertThat(registered.getProfileImagePath()).isEqualTo("assets/profile.jpg");
        ArrayList<User> persisted = loadUsers();
        assertThat(persisted).hasSize(1);
        assertThat(persisted.get(0).getId()).isEqualTo(registered.getId());
    }

    @Test
    void shouldRejectDuplicateEmailIgnoringCase_withoutReplacingExistingUser() throws IOException {
        // Arrange
        User existing = new User("Existing", "Ayu@Example.Test", "old");
        storeUsers(existing);

        // Act / Assert
        assertThatThrownBy(() -> service.registerUser("New", "ayu@example.test", "new"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Email sudah terdaftar");
        ArrayList<User> persisted = loadUsers();
        assertThat(persisted).hasSize(1);
        assertThat(persisted.get(0).getId()).isEqualTo(existing.getId());
        assertThat(persisted.get(0).getUsername()).isEqualTo("Existing");
    }

    @Test
    void shouldAppendNewUser_whenExistingEmailIsDifferent() throws IOException {
        // Arrange
        User existing = new User("Existing", "existing@example.test", "existing-password");
        storeUsers(existing);

        // Act
        User registered = service.registerUser("New", "new@example.test", "new-password");

        // Assert
        ArrayList<User> persisted = loadUsers();
        assertThat(persisted).hasSize(2);
        assertThat(persisted.get(0).getId()).isEqualTo(existing.getId());
        assertThat(persisted.get(1).getId()).isEqualTo(registered.getId());
        assertThat(persisted.get(1).getEmail()).isEqualTo("new@example.test");
    }

    @Test
    void shouldReplaceMatchingUserAndUpdateSessionCopy() throws IOException {
        // Arrange
        User existing = new User("Ayu", "ayu@example.test", "old");
        storeUsers(existing);
        User updated = new User("Ayu Updated", "ayu@example.test", "new");

        // Act
        service.updateUser(updated);

        // Assert
        ArrayList<User> persisted = loadUsers();
        assertThat(persisted).hasSize(1);
        assertThat(persisted.get(0).getUsername()).isEqualTo("Ayu Updated");
        assertThat(persisted.get(0).getPassword()).isEqualTo("new");
        assertThat(SessionManager.getInstance().getCurrentUser()).isNotSameAs(updated);
        assertThat(SessionManager.getInstance().getCurrentUser().getId()).isEqualTo(updated.getId());
    }

    @Test
    void shouldKeepStoredUsersAndStillSetSession_whenNoEmailMatches() throws IOException {
        // Arrange
        User existing = new User("Existing", "existing@example.test", "old");
        storeUsers(existing);
        User newUser = new User("New", "new@example.test", "secret");

        // Act
        service.updateUser(newUser);

        // Assert
        ArrayList<User> persisted = loadUsers();
        assertThat(persisted).hasSize(1);
        assertThat(persisted.get(0).getId()).isEqualTo(existing.getId());
        assertThat(persisted.get(0).getUsername()).isEqualTo("Existing");
        assertThat(SessionManager.getInstance().getCurrentUser().getEmail()).isEqualTo("new@example.test");
    }
}
