package com.example.praventa.utils;

import com.example.praventa.controller.BaseSidebarController;
import com.example.praventa.model.users.User;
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

    @Test
    void shouldTrackCurrentUserAndClearLoginState() {
        assertThat(Session.isLoggedIn()).isFalse();
        assertThat(Session.getCurrentUser()).isNull();
        assertThat(Session.getCurrentUserId()).isNull();

        User user = new User(42, "sari", null, null, null, null);
        Session.setCurrentUser(user);

        assertThat(Session.isLoggedIn()).isTrue();
        assertThat(Session.getCurrentUser()).isSameAs(user);
        assertThat(Session.getCurrentUserId()).isEqualTo("42");

        Session.clear();

        assertThat(Session.isLoggedIn()).isFalse();
        assertThat(Session.getCurrentUser()).isNull();
        assertThat(Session.getCurrentUserId()).isNull();
    }

    @Test
    void shouldExposeDefaultPageAndSidebarController() {
        Session.setDefaultPage("dashboard.fxml");
        BaseSidebarController sidebar = mock(BaseSidebarController.class);
        Session.setSidebarController(sidebar);

        assertThat(Session.getDefaultPage()).isEqualTo("dashboard.fxml");
        assertThat(Session.getSidebarController()).isSameAs(sidebar);
    }

    @Test
    void shouldTrackPersonalDiseaseUpdateFlag() {
        Session.setUpdatedPersonalDisease(true);

        assertThat(Session.isUpdatedPersonalDisease()).isTrue();

        Session.setUpdatedPersonalDisease(false);

        assertThat(Session.isUpdatedPersonalDisease()).isFalse();
    }
}
