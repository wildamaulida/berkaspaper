package com.example.praventa.utils;

import com.example.praventa.controller.BaseSidebarController;
import com.example.praventa.model.users.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SessionTest {

    private User originalUser;
    private String originalDefaultPage;
    private BaseSidebarController originalSidebarController;
    private boolean originalDiseaseUpdated;

    @BeforeEach
    void preserveAndResetSessionState() {
        originalUser = Session.getCurrentUser();
        originalDefaultPage = Session.getDefaultPage();
        originalSidebarController = Session.getSidebarController();
        originalDiseaseUpdated = Session.isUpdatedPersonalDisease();
        Session.clear();
        Session.setDefaultPage("beranda_user.fxml");
        Session.setSidebarController(null);
        Session.setUpdatedPersonalDisease(false);
    }

    @AfterEach
    void restoreSessionState() {
        Session.setCurrentUser(originalUser);
        Session.setDefaultPage(originalDefaultPage);
        Session.setSidebarController(originalSidebarController);
        Session.setUpdatedPersonalDisease(originalDiseaseUpdated);
    }

    @Test
    void shouldStoreAndClearCurrentUserAndExposeItsIdentifier() {
        // Arrange
        User user = new User(42, "nara", "nara@example.test", "user", null, null);

        // Assert initial state
        assertNull(Session.getCurrentUser());
        assertFalse(Session.isLoggedIn());
        assertNull(Session.getCurrentUserId());

        // Act
        Session.setCurrentUser(user);

        // Assert logged-in state
        assertSame(user, Session.getCurrentUser());
        assertTrue(Session.isLoggedIn());
        assertEquals("42", Session.getCurrentUserId());

        // Act
        Session.clear();

        // Assert logged-out state
        assertNull(Session.getCurrentUser());
        assertFalse(Session.isLoggedIn());
        assertNull(Session.getCurrentUserId());
    }

    @Test
    void shouldStoreDefaultPageAndSidebarController() {
        // Arrange
        BaseSidebarController sidebar = new TestSidebarController();

        // Act
        Session.setDefaultPage("dashboard.fxml");
        Session.setSidebarController(sidebar);

        // Assert
        assertEquals("dashboard.fxml", Session.getDefaultPage());
        assertSame(sidebar, Session.getSidebarController());
    }

    @Test
    void shouldStorePersonalDiseaseUpdatedFlagInBothStates() {
        // Act & Assert
        Session.setUpdatedPersonalDisease(true);
        assertTrue(Session.isUpdatedPersonalDisease());

        Session.setUpdatedPersonalDisease(false);
        assertFalse(Session.isUpdatedPersonalDisease());
    }

    private static final class TestSidebarController extends BaseSidebarController {
        @Override
        public void loadPage(String fxmlName) {
            // No UI navigation is needed to exercise Session's state holder.
        }
    }
}
