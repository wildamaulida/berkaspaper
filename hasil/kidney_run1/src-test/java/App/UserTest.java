package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void shouldInitializeAnIdentifierForBothConstructors() {
        User empty = new User();
        User populated = new User("Ayu", "ayu@example.test", "secret");

        assertThat(UUID.fromString(empty.getId())).isNotNull();
        assertThat(UUID.fromString(populated.getId())).isNotNull();
        assertThat(populated.getUsername()).isEqualTo("Ayu");
        assertThat(populated.getEmail()).isEqualTo("ayu@example.test");
        assertThat(populated.getPassword()).isEqualTo("secret");
    }

    @Test
    void shouldCopyAllFieldsAndTreatmentData() {
        User original = populatedUser();
        original.setUserData(new UserData());

        User copy = new User(original);

        assertThat(copy.getId()).isEqualTo(original.getId());
        assertThat(copy.getUsername()).isEqualTo(original.getUsername());
        assertThat(copy.getEmail()).isEqualTo(original.getEmail());
        assertThat(copy.getPassword()).isEqualTo(original.getPassword());
        assertThat(copy.getPhoneNumber()).isEqualTo(original.getPhoneNumber());
        assertThat(copy.getDateOfBirth()).isEqualTo(original.getDateOfBirth());
        assertThat(copy.getTreatmentType()).isEqualTo(original.getTreatmentType());
        assertThat(copy.getProfileImagePath()).isEqualTo(original.getProfileImagePath());
        assertThat(copy.getUserData()).isSameAs(original.getUserData());
    }

    @Test
    void shouldCopyMutableProfileFieldsWithoutChangingTheIdentifier() {
        User user = populatedUser();
        String originalId = user.getId();
        UserData data = new UserData();
        User replacement = new User("Budi", "budi@example.test", "new-secret");
        replacement.setPhoneNumber("081234");
        replacement.setDateOfBirth("2000-02-03");
        replacement.setTreatmentType("CAPD");
        replacement.setProfileImagePath("new.png");
        replacement.setUserData(data);

        user.copyFrom(replacement);

        assertThat(user.getId()).isEqualTo(originalId);
        assertThat(user.getUsername()).isEqualTo("Budi");
        assertThat(user.getEmail()).isEqualTo("budi@example.test");
        assertThat(user.getPassword()).isEqualTo("new-secret");
        assertThat(user.getPhoneNumber()).isEqualTo("081234");
        assertThat(user.getDateOfBirth()).isEqualTo("2000-02-03");
        assertThat(user.getTreatmentType()).isEqualTo("CAPD");
        assertThat(user.getProfileImagePath()).isEqualTo("new.png");
        assertThat(user.getUserData()).isSameAs(data);
    }

    @Test
    void shouldLazilyKeepUserDataByTreatmentType() {
        User user = new User("Ayu", "ayu@example.test", "secret");
        user.setTreatmentType("CAPD");
        assertThat(user.getUserData()).isNotNull();
        UserData capdData = new UserData();
        user.setUserData(capdData);

        assertThat(user.getUserData()).isSameAs(capdData);

        user.setTreatmentType("Transplantasi");
        UserData transplantData = user.getUserData();

        assertThat(transplantData).isNotNull().isNotSameAs(capdData);
        user.setTreatmentType("CAPD");
        assertThat(user.getUserData()).isSameAs(capdData);
    }

    @Test
    void shouldLazilyCreateUserDataWhenNoTreatmentTypeIsSet() {
        User user = new User("Ayu", "ayu@example.test", "secret");

        UserData first = user.getUserData();

        assertThat(first).isNotNull();
        assertThat(user.getUserData()).isSameAs(first);
    }

    @Test
    void shouldNotAssociateUserDataUntilATreatmentTypeIsSet() {
        User user = new User("Ayu", "ayu@example.test", "secret");
        UserData unassociated = new UserData();

        user.setUserData(unassociated);
        user.setTreatmentType("CAPD");

        assertThat(user.getUserData()).isNotSameAs(unassociated);
    }

    @Test
    void shouldCopyTreatmentDataInitializedByTheTreatmentType() {
        User user = new User("Ayu", "ayu@example.test", "secret");
        user.setTreatmentType("CAPD");

        User copy = new User(user);

        assertThat(copy.getUserData()).isSameAs(user.getUserData());
    }

    @Test
    void shouldAllowAllProfilePropertiesToBeUpdated() {
        User user = new User();
        user.setId("custom-id");
        user.setUsername("Ayu");
        user.setEmail("ayu@example.test");
        user.setPassword("secret");
        user.setPhoneNumber("081234");
        user.setDateOfBirth("2000-02-03");
        user.setProfileImagePath("profile.png");

        assertThat(user.getId()).isEqualTo("custom-id");
        assertThat(user.getUsername()).isEqualTo("Ayu");
        assertThat(user.getEmail()).isEqualTo("ayu@example.test");
        assertThat(user.getPassword()).isEqualTo("secret");
        assertThat(user.getPhoneNumber()).isEqualTo("081234");
        assertThat(user.getDateOfBirth()).isEqualTo("2000-02-03");
        assertThat(user.getProfileImagePath()).isEqualTo("profile.png");
    }

    private User populatedUser() {
        User user = new User("Ayu", "ayu@example.test", "secret");
        user.setPhoneNumber("081234");
        user.setDateOfBirth("2000-02-03");
        user.setTreatmentType("CAPD");
        user.setProfileImagePath("profile.png");
        return user;
    }
}
