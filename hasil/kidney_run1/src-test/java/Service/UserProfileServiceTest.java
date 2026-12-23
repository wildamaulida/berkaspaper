package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import App.User;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class UserProfileServiceTest {

    @Test
    void shouldChangePasswordWhenOldPasswordAndConfirmationMatch() {
        User user = new User("Ayu", "ayu@example.test", "old");

        boolean changed = new UserProfileService().changePassword(user, "old", "new", "new");

        assertThat(changed).isTrue();
        assertThat(user.getPassword()).isEqualTo("new");
    }

    @Test
    void shouldKeepPasswordWhenOldPasswordDoesNotMatch() {
        User user = new User("Ayu", "ayu@example.test", "old");

        boolean changed = new UserProfileService().changePassword(user, "wrong", "new", "new");

        assertThat(changed).isFalse();
        assertThat(user.getPassword()).isEqualTo("old");
    }

    @Test
    void shouldKeepPasswordWhenConfirmationDoesNotMatch() {
        User user = new User("Ayu", "ayu@example.test", "old");

        boolean changed = new UserProfileService().changePassword(user, "old", "new", "different");

        assertThat(changed).isFalse();
        assertThat(user.getPassword()).isEqualTo("old");
    }

    @Test
    void shouldDelegateProfileUpdatesToTheUserService() throws IOException {
        UserService.getInstance();
        UserService delegate = mock(UserService.class);
        User user = new User("Ayu", "ayu@example.test", "secret");

        try (MockedStatic<UserService> userService = Mockito.mockStatic(UserService.class)) {
            when(UserService.getInstance()).thenReturn(delegate);

            new UserProfileService().updateUser(user);

            verify(delegate).updateUser(user);
        }
    }

    @Test
    void shouldPropagateErrorsFromTheUserService() throws IOException {
        UserService.getInstance();
        UserService delegate = mock(UserService.class);
        User user = new User("Ayu", "ayu@example.test", "secret");
        IOException failure = new IOException("save failed");
        doThrow(failure).when(delegate).updateUser(user);

        try (MockedStatic<UserService> userService = Mockito.mockStatic(UserService.class)) {
            when(UserService.getInstance()).thenReturn(delegate);

            assertThatThrownBy(() -> new UserProfileService().updateUser(user)).isSameAs(failure);
        }
    }
}
