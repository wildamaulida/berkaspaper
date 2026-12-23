package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class SessionManagerTest {

    private final SessionManager manager = SessionManager.getInstance();

    @AfterEach
    void clearSession() {
        manager.clearSession();
    }

    @Test
    void shouldReturnSameSingletonInstance() {
        // Act / Assert
        assertThat(SessionManager.getInstance()).isSameAs(manager);
    }

    @Test
    void shouldCreateAndCacheInstance_whenSingletonHasNotBeenInitialized() throws ReflectiveOperationException {
        // Arrange
        Field instanceField = SessionManager.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        SessionManager originalInstance = (SessionManager) instanceField.get(null);
        instanceField.set(null, null);

        try {
            // Act
            SessionManager created = SessionManager.getInstance();

            // Assert
            assertThat(created).isNotNull();
            assertThat(SessionManager.getInstance()).isSameAs(created);
        } finally {
            instanceField.set(null, originalInstance);
        }
    }

    @Test
    void shouldExposeCurrentUserThroughProperty() {
        // Arrange
        User user = new User("Ayu", "ayu@example.test", "secret");

        // Act
        manager.setCurrentUser(user);

        // Assert
        assertThat(manager.currentUserProperty().get()).isSameAs(user);
        assertThat(manager.getCurrentUser()).isSameAs(user);
    }

    @Test
    void shouldReplaceCurrentUser_whenEmailMatches() {
        // Arrange
        manager.setCurrentUser(new User("Ayu", "ayu@example.test", "old"));
        User updated = new User("Ayu Updated", "ayu@example.test", "new");

        // Act
        manager.updateCurrentUser(updated);

        // Assert
        assertThat(manager.getCurrentUser()).isSameAs(updated);
    }

    @Test
    void shouldKeepCurrentUser_whenEmailDoesNotMatch() {
        // Arrange
        User current = new User("Ayu", "ayu@example.test", "secret");
        manager.setCurrentUser(current);

        // Act
        manager.updateCurrentUser(new User("Budi", "budi@example.test", "secret"));

        // Assert
        assertThat(manager.getCurrentUser()).isSameAs(current);
    }

    @Test
    void shouldKeepSessionEmpty_whenUpdatingWithoutCurrentUser() {
        // Act
        manager.updateCurrentUser(new User("Ayu", "ayu@example.test", "secret"));

        // Assert
        assertThat(manager.getCurrentUser()).isNull();
    }

    @Test
    void shouldClearCurrentUser() {
        // Arrange
        manager.setCurrentUser(new User("Ayu", "ayu@example.test", "secret"));

        // Act
        manager.clearSession();

        // Assert
        assertThat(manager.getCurrentUser()).isNull();
    }
}
