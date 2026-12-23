package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;

import App.User;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

class UserProfileServiceTest {

    @Test
    void shouldChangePasswordWhenOldAndConfirmationPasswordsMatch() {
        User user = new User("Ayu", "ayu@example.test", "old-password");

        boolean changed =
                new UserProfileService().changePassword(user, "old-password", "new-password", "new-password");

        assertThat(changed).isTrue();
        assertThat(user.getPassword()).isEqualTo("new-password");
    }

    @Test
    void shouldKeepPasswordWhenOldPasswordDoesNotMatch() {
        User user = new User("Ayu", "ayu@example.test", "old-password");

        boolean changed =
                new UserProfileService().changePassword(user, "incorrect", "new-password", "new-password");

        assertThat(changed).isFalse();
        assertThat(user.getPassword()).isEqualTo("old-password");
    }

    @Test
    void shouldKeepPasswordWhenNewPasswordConfirmationDiffers() {
        User user = new User("Ayu", "ayu@example.test", "old-password");

        boolean changed =
                new UserProfileService().changePassword(user, "old-password", "new-password", "different");

        assertThat(changed).isFalse();
        assertThat(user.getPassword()).isEqualTo("old-password");
    }

    @Test
    void shouldDelegateUserUpdateToSingletonService() throws IOException {
        User user = new User("Ayu", "ayu@example.test", "secret");
        UserService delegate = mock(UserService.class);

        try (MockedStatic<UserService> userService = mockStatic(UserService.class)) {
            userService.when(UserService::getInstance).thenReturn(delegate);

            new UserProfileService().updateUser(user);

            verify(delegate).updateUser(user);
        }
    }

    @Test
    void shouldPropagateStorageFailureFromUserService() throws IOException {
        User user = new User("Ayu", "ayu@example.test", "secret");
        IOException expected = new IOException("storage unavailable");
        UserService delegate = mock(UserService.class);
        doThrow(expected).when(delegate).updateUser(user);

        try (MockedStatic<UserService> userService = mockStatic(UserService.class)) {
            userService.when(UserService::getInstance).thenReturn(delegate);

            assertThatThrownBy(() -> new UserProfileService().updateUser(user))
                    .isSameAs(expected);
            verify(delegate).updateUser(user);
        }
    }
}
