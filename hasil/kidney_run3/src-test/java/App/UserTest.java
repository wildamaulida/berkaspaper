package App;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void shouldAssignUniqueUuid_whenCreated() {
        // Act
        User first = new User();
        User second = new User("Ayu", "ayu@example.test", "secret");

        // Assert
        assertThat(first.getId()).isNotBlank();
        assertThat(second.getId()).isNotBlank().isNotEqualTo(first.getId());
    }

    @Test
    void shouldStoreAndReturnProfileFields() {
        // Arrange
        User user = new User();

        // Act
        user.setId("user-1");
        user.setUsername("Ayu");
        user.setEmail("ayu@example.test");
        user.setPassword("secret");
        user.setPhoneNumber("08123456789");
        user.setDateOfBirth("2000-01-02");
        user.setTreatmentType("CAPD");
        user.setProfileImagePath("profile.png");

        // Assert
        assertThat(user.getId()).isEqualTo("user-1");
        assertThat(user.getUsername()).isEqualTo("Ayu");
        assertThat(user.getEmail()).isEqualTo("ayu@example.test");
        assertThat(user.getPassword()).isEqualTo("secret");
        assertThat(user.getPhoneNumber()).isEqualTo("08123456789");
        assertThat(user.getDateOfBirth()).isEqualTo("2000-01-02");
        assertThat(user.getTreatmentType()).isEqualTo("CAPD");
        assertThat(user.getProfileImagePath()).isEqualTo("profile.png");
        assertThat(user.getUserData()).isNotNull();
    }

    @Test
    void shouldKeepUserDataByTreatmentType() {
        // Arrange
        User user = new User("Ayu", "ayu@example.test", "secret");
        UserData capdData = new UserData();
        user.setTreatmentType("CAPD");
        user.setUserData(capdData);

        // Act
        user.setTreatmentType("Hemodialisis");
        UserData hemodialysisData = user.getUserData();
        user.setTreatmentType("CAPD");

        // Assert
        assertThat(user.getUserData()).isSameAs(capdData);
        assertThat(hemodialysisData).isNotSameAs(capdData);
    }

    @Test
    void shouldLeaveTreatmentDataUnassociated_whenTreatmentTypeIsMissing() {
        // Arrange
        User user = new User("Ayu", "ayu@example.test", "secret");
        UserData suppliedData = new UserData();

        // Act
        user.setUserData(suppliedData);

        // Assert
        assertThat(user.getTreatmentType()).isNull();
        assertThat(user.getUserData()).isNotSameAs(suppliedData);
    }

    @Test
    void shouldCreateStableUserDataOnFirstAccess_withoutTreatmentType() {
        // Arrange
        User user = new User("Ayu", "ayu@example.test", "secret");

        // Act
        UserData first = user.getUserData();

        // Assert
        assertThat(first).isNotNull();
        assertThat(user.getUserData()).isSameAs(first);
    }

    @Test
    void shouldCreateTreatmentDataWhenTreatmentChanges() {
        // Arrange
        User user = new User("Ayu", "ayu@example.test", "secret");

        // Act
        user.setTreatmentType("CAPD");
        User copy = new User(user);

        // Assert
        assertThat(copy.getTreatmentType()).isEqualTo("CAPD");
        assertThat(copy.getUserData()).isSameAs(user.getUserData());
    }

    @Test
    void shouldCopyProfileAndDataWithoutChangingTargetId() {
        // Arrange
        User source = new User("Source", "source@example.test", "password");
        source.setPhoneNumber("123");
        source.setTreatmentType("Transplantasi");
        UserData data = new UserData();
        source.setUserData(data);
        User copy = new User(source);
        User target = new User("Target", "target@example.test", "old-password");
        String targetId = target.getId();

        // Act
        target.copyFrom(source);

        // Assert
        assertThat(copy.getId()).isEqualTo(source.getId());
        assertThat(copy.getEmail()).isEqualTo(source.getEmail());
        assertThat(copy.getUserData()).isSameAs(data);
        assertThat(target.getId()).isEqualTo(targetId);
        assertThat(target.getUsername()).isEqualTo("Source");
        assertThat(target.getPhoneNumber()).isEqualTo("123");
        assertThat(target.getUserData()).isSameAs(data);
    }
}
