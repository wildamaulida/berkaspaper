package com.example.praventa.utils;

import com.example.praventa.controller.BaseSidebarController;
import com.example.praventa.model.users.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class SessionTest {

    @BeforeEach
    void resetSessionState() {
        Session.clear();
        Session.setDefaultPage("beranda_user.fxml");
        Session.setSidebarController(null);
        Session.setUpdatedPersonalDisease(false);
    }

    @AfterEach
    void clearSessionState() {
        Session.clear();
        Session.setDefaultPage("beranda_user.fxml");
        Session.setSidebarController(null);
        Session.setUpdatedPersonalDisease(false);
    }

    @Test
    void shouldExposeDefaultAndConfiguredPage() {
        // Arrange & Act
        String initialPage = Session.getDefaultPage();
        Session.setDefaultPage("profil.fxml");

        // Assert
        assertThat(initialPage).isEqualTo("beranda_user.fxml");
        assertThat(Session.getDefaultPage()).isEqualTo("profil.fxml");
    }

    @Test
    void shouldTrackLoggedInUserAndReturnIdAsText() {
        // Arrange
        User user = new User(42, "user42", "user42@example.test", "user", null, null);

        // Act
        Session.setCurrentUser(user);

        // Assert
        assertThat(Session.getCurrentUser()).isSameAs(user);
        assertThat(Session.isLoggedIn()).isTrue();
        assertThat(Session.getCurrentUserId()).isEqualTo("42");
    }

    @Test
    void shouldRepresentLoggedOutStateWithNullUserAndId() {
        // Arrange & Act
        Session.setCurrentUser(null);

        // Assert
        assertThat(Session.getCurrentUser()).isNull();
        assertThat(Session.isLoggedIn()).isFalse();
        assertThat(Session.getCurrentUserId()).isNull();
    }

    @Test
    void shouldClearCurrentUser() {
        // Arrange
        Session.setCurrentUser(new User(3, "user3", "user3@example.test", "user", null, null));

        // Act
        Session.clear();

        // Assert
        assertThat(Session.getCurrentUser()).isNull();
        assertThat(Session.isLoggedIn()).isFalse();
    }

    @Test
    void shouldRetainSidebarControllerReference() {
        // Arrange
        BaseSidebarController controller = mock(BaseSidebarController.class);

        // Act
        Session.setSidebarController(controller);

        // Assert
        assertThat(Session.getSidebarController()).isSameAs(controller);
    }

    @Test
    void shouldRoundTripPersonalDiseaseUpdatedFlag() {
        // Arrange
        assertThat(Session.isUpdatedPersonalDisease()).isFalse();

        // Act
        Session.setUpdatedPersonalDisease(true);

        // Assert
        assertThat(Session.isUpdatedPersonalDisease()).isTrue();
    }
}
