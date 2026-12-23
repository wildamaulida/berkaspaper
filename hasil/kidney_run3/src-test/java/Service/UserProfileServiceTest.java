package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import App.User;
import java.io.IOException;
import java.util.ArrayList;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;

@ResourceLock("src/database/users.xml")
class UserProfileServiceTest extends UserFileTestSupport {

    @AfterEach
    void clearSession() {
        App.SessionManager.getInstance().clearSession();
    }

    @Test
    void shouldChangePassword_whenOldPasswordMatches() {
        // Arrange
        User user = mock(User.class);
        when(user.getPassword()).thenReturn("old-password");

        // Act
        boolean changed = new UserProfileService()
                .changePassword(user, "old-password", "new-password", "new-password");

        // Assert
        assertThat(changed).isTrue();
        verify(user).setPassword("new-password");
    }

    @ParameterizedTest
    @CsvSource({
        "wrong-password,new-password,new-password",
        "old-password,new-password,different-password"
    })
    void shouldNotChangePassword_whenValidationFails(
            String oldPassword, String newPassword, String confirmPassword) {
        // Arrange
        User user = mock(User.class);
        when(user.getPassword()).thenReturn("old-password");

        // Act
        boolean changed = new UserProfileService()
                .changePassword(user, oldPassword, newPassword, confirmPassword);

        // Assert
        assertThat(changed).isFalse();
        verify(user, never()).setPassword(org.mockito.ArgumentMatchers.anyString());
    }

    @Test
    void shouldPersistUserUpdate_whenDelegatingToUserService() throws IOException {
        // Arrange
        User original = new User("Ayu", "ayu@example.test", "old-password");
        storeUsers(original);
        User updated = new User("Ayu Baru", "ayu@example.test", "new-password");

        // Act
        new UserProfileService().updateUser(updated);

        // Assert
        ArrayList<User> persisted = loadUsers();
        assertThat(persisted).hasSize(1);
        assertThat(persisted.get(0).getUsername()).isEqualTo("Ayu Baru");
        assertThat(persisted.get(0).getPassword()).isEqualTo("new-password");
        assertThat(App.SessionManager.getInstance().getCurrentUser()).isNotSameAs(updated);
        assertThat(App.SessionManager.getInstance().getCurrentUser().getEmail()).isEqualTo("ayu@example.test");
    }
}
