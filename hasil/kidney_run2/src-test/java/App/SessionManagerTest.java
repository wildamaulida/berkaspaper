package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SessionManagerTest {
    private SessionManager session;

    @BeforeEach
    void createFreshSingleton() throws ReflectiveOperationException {
        setSingletonInstance(null);
        session = SessionManager.getInstance();
    }

    @AfterEach
    void clearSharedSession() throws ReflectiveOperationException {
        if (session != null) {
            session.clearSession();
        }
        setSingletonInstance(null);
    }

    @Test
    void shouldReturnTheSameSingletonInstance() {
        assertThat(SessionManager.getInstance()).isSameAs(session);
    }

    @Test
    void shouldExposeAndUpdateCurrentUserProperty() {
        User user = new User("Ayu", "ayu@example.test", "secret");

        session.currentUserProperty().set(user);

        assertThat(session.getCurrentUser()).isSameAs(user);
        session.setCurrentUser(null);
        assertThat(session.currentUserProperty().get()).isNull();
    }

    @Test
    void shouldReplaceCurrentUserWhenUpdatedEmailMatches() {
        User current = new User("Ayu", "ayu@example.test", "old");
        User updated = new User("Ayu", "ayu@example.test", "new");
        session.setCurrentUser(current);

        session.updateCurrentUser(updated);

        assertThat(session.getCurrentUser()).isSameAs(updated);
    }

    @Test
    void shouldKeepCurrentUserWhenUpdatedEmailDiffers() {
        User current = new User("Ayu", "ayu@example.test", "old");
        session.setCurrentUser(current);

        session.updateCurrentUser(new User("Budi", "budi@example.test", "new"));

        assertThat(session.getCurrentUser()).isSameAs(current);
    }

    @Test
    void shouldKeepEmptySessionWhenUpdatingWithoutCurrentUser() {
        session.updateCurrentUser(new User("Ayu", "ayu@example.test", "secret"));

        assertThat(session.getCurrentUser()).isNull();
    }

    @Test
    void shouldClearCurrentUser() {
        session.setCurrentUser(new User("Ayu", "ayu@example.test", "secret"));

        session.clearSession();

        assertThat(session.getCurrentUser()).isNull();
    }

    private void setSingletonInstance(SessionManager value) throws ReflectiveOperationException {
        Field instance = SessionManager.class.getDeclaredField("instance");
        instance.setAccessible(true);
        instance.set(null, value);
    }
}
