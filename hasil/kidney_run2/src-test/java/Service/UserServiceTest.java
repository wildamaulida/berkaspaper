package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import App.DataStorage;
import App.SessionManager;
import App.User;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.UsersFileFixture;

class UserServiceTest {
    private UserService service;
    private final SessionManager session = SessionManager.getInstance();
    private UsersFileFixture fixture;

    @BeforeEach
    void preserveAndClearSharedState() throws IOException, ReflectiveOperationException {
        fixture = new UsersFileFixture();
        session.clearSession();
        resetSingleton();
        service = UserService.getInstance();
        DataStorage.saveUsers(new ArrayList<>());
    }

    @AfterEach
    void restoreSharedState() throws IOException, ReflectiveOperationException {
        session.clearSession();
        fixture.close();
        resetSingleton();
    }

    @Test
    void shouldReturnSameServiceSingleton() {
        assertThat(UserService.getInstance()).isSameAs(service);
    }

    @Test
    void shouldRegisterAndPersistNewUser() throws IOException {
        User registered = service.registerUser("Ayu", "ayu@example.test", "secret");

        assertThat(registered.getUsername()).isEqualTo("Ayu");
        assertThat(registered.getEmail()).isEqualTo("ayu@example.test");
        assertThat(registered.getPassword()).isEqualTo("secret");
        assertThat(registered.getProfileImagePath()).isEqualTo("assets/profile.jpg");
        assertThat(DataStorage.loadUsers())
                .extracting(User::getEmail)
                .containsExactly("ayu@example.test");
    }

    @Test
    void shouldRejectRegistrationWhenEmailAlreadyExistsIgnoringCase() throws IOException {
        User existing = new User("Ayu", "ayu@example.test", "secret");
        ArrayList<User> users = new ArrayList<>();
        users.add(existing);
        DataStorage.saveUsers(users);

        assertThatThrownBy(() -> service.registerUser("Other", "AYU@EXAMPLE.TEST", "new-password"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Email sudah terdaftar");
        assertThat(DataStorage.loadUsers())
                .extracting(User::getEmail)
                .containsExactly("ayu@example.test");
    }

    @Test
    void shouldRegisterDifferentEmailWhenAnotherUserAlreadyExists() throws IOException {
        User existing = new User("Budi", "budi@example.test", "secret");
        ArrayList<User> users = new ArrayList<>();
        users.add(existing);
        DataStorage.saveUsers(users);

        User registered = service.registerUser("Ayu", "ayu@example.test", "new-secret");

        assertThat(registered.getEmail()).isEqualTo("ayu@example.test");
        assertThat(DataStorage.loadUsers())
                .extracting(User::getEmail)
                .containsExactly("budi@example.test", "ayu@example.test");
    }

    @Test
    void shouldReplaceStoredUserAndSetSessionCopyWhenEmailMatches() throws IOException {
        User original = new User("Ayu", "ayu@example.test", "old-password");
        ArrayList<User> users = new ArrayList<>();
        users.add(original);
        DataStorage.saveUsers(users);
        User updated = new User("Ayu Updated", "ayu@example.test", "new-password");

        service.updateUser(updated);

        assertThat(DataStorage.loadUsers())
                .extracting(User::getUsername, User::getPassword)
                .containsExactly(org.assertj.core.groups.Tuple.tuple("Ayu Updated", "new-password"));
        assertThat(session.getCurrentUser()).isNotSameAs(updated);
        assertThat(session.getCurrentUser().getUsername()).isEqualTo("Ayu Updated");
        assertThat(session.getCurrentUser().getId()).isEqualTo(updated.getId());
    }

    @Test
    void shouldKeepStoredUsersButStillSetSessionWhenEmailDoesNotMatch() throws IOException {
        User stored = new User("Stored", "stored@example.test", "stored-password");
        ArrayList<User> users = new ArrayList<>();
        users.add(stored);
        DataStorage.saveUsers(users);
        User update = new User("New", "new@example.test", "new-password");

        service.updateUser(update);

        assertThat(DataStorage.loadUsers())
                .extracting(User::getEmail)
                .containsExactly("stored@example.test");
        assertThat(session.getCurrentUser().getEmail()).isEqualTo("new@example.test");
    }

    private void resetSingleton() throws ReflectiveOperationException {
        Field instance = UserService.class.getDeclaredField("instance");
        instance.setAccessible(true);
        instance.set(null, null);
    }
}
