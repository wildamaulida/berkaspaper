package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SessionManagerTest {
    private final SessionManager sessionManager = SessionManager.getInstance();

    @BeforeEach
    void clearExistingSession() {
        sessionManager.clearSession();
    }

    @AfterEach
    void clearSessionAfterTest() {
        sessionManager.clearSession();
    }

    @Test
    void shouldReturnTheSameSingletonInstance() {
        assertThat(SessionManager.getInstance()).isSameAs(sessionManager);
    }

    @Test
    void shouldInitializeTheSingletonWhenNoInstanceExists() throws ReflectiveOperationException {
        Field instanceField = SessionManager.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        Object existing = instanceField.get(null);
        try {
            instanceField.set(null, null);

            SessionManager initialized = SessionManager.getInstance();

            assertThat(initialized).isNotNull();
            assertThat(SessionManager.getInstance()).isSameAs(initialized);
        } finally {
            instanceField.set(null, existing);
        }
    }

    @Test
    void shouldExposeAndUpdateTheCurrentUserProperty() {
        User user = new User("Ayu", "ayu@example.test", "secret");

        sessionManager.currentUserProperty().set(user);

        assertThat(sessionManager.getCurrentUser()).isSameAs(user);
        assertThat(sessionManager.currentUserProperty().get()).isSameAs(user);
    }

    @Test
    void shouldReplaceTheSessionUserWhenTheEmailMatches() {
        User current = new User("Ayu", "ayu@example.test", "old");
        User updated = new User("Ayu", "ayu@example.test", "new");
        sessionManager.setCurrentUser(current);

        sessionManager.updateCurrentUser(updated);

        assertThat(sessionManager.getCurrentUser()).isSameAs(updated);
    }

    @Test
    void shouldKeepTheSessionUserWhenTheEmailDoesNotMatch() {
        User current = new User("Ayu", "ayu@example.test", "old");
        User unrelated = new User("Budi", "budi@example.test", "new");
        sessionManager.setCurrentUser(current);

        sessionManager.updateCurrentUser(unrelated);

        assertThat(sessionManager.getCurrentUser()).isSameAs(current);
    }

    @Test
    void shouldNotCreateASessionWhenUpdatingWithoutACurrentUser() {
        User updated = new User("Ayu", "ayu@example.test", "new");

        sessionManager.updateCurrentUser(updated);

        assertThat(sessionManager.getCurrentUser()).isNull();
    }

    @Test
    void shouldClearTheCurrentUser() {
        sessionManager.setCurrentUser(new User("Ayu", "ayu@example.test", "secret"));

        sessionManager.clearSession();

        assertThat(sessionManager.getCurrentUser()).isNull();
    }
}
