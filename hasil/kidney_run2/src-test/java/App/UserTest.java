package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void shouldCreateUniqueIdsForDefaultAndParameterizedUsers() {
        User first = new User();
        User second = new User("Ayu", "ayu@example.test", "secret");

        assertThat(first.getId()).isNotBlank();
        assertThat(second.getId()).isNotBlank().isNotEqualTo(first.getId());
        assertThat(second.getUsername()).isEqualTo("Ayu");
        assertThat(second.getEmail()).isEqualTo("ayu@example.test");
        assertThat(second.getPassword()).isEqualTo("secret");
    }

    @Test
    void shouldStoreAllProfileProperties() {
        User user = new User();
        user.setId("id-1");
        user.setUsername("Ayu");
        user.setEmail("ayu@example.test");
        user.setPassword("secret");
        user.setPhoneNumber("081234");
        user.setDateOfBirth("2000-01-02");
        user.setProfileImagePath("profile.jpg");

        assertThat(user.getId()).isEqualTo("id-1");
        assertThat(user.getUsername()).isEqualTo("Ayu");
        assertThat(user.getEmail()).isEqualTo("ayu@example.test");
        assertThat(user.getPassword()).isEqualTo("secret");
        assertThat(user.getPhoneNumber()).isEqualTo("081234");
        assertThat(user.getDateOfBirth()).isEqualTo("2000-01-02");
        assertThat(user.getProfileImagePath()).isEqualTo("profile.jpg");
    }

    @Test
    void shouldKeepUserDataPerTreatmentType() {
        User user = new User();
        user.setTreatmentType("CAPD");
        UserData capdData = new UserData();
        user.setUserData(capdData);
        user.setTreatmentType("Hemodialisis");
        UserData hemodialysisData = new UserData();
        user.setUserData(hemodialysisData);

        assertThat(user.getUserData()).isSameAs(hemodialysisData);
        user.setTreatmentType("CAPD");
        assertThat(user.getUserData()).isSameAs(capdData);
    }

    @Test
    void shouldCreateUserDataWhenTreatmentHasNoAssociatedData() {
        User user = new User();
        user.setTreatmentType("Transplantasi");

        UserData data = user.getUserData();

        assertThat(data).isNotNull();
        assertThat(user.getUserData()).isSameAs(data);
    }

    @Test
    void shouldCreateUserDataOnFirstAccessBeforeTreatmentIsSet() {
        User user = new User();

        UserData data = user.getUserData();

        assertThat(data).isNotNull();
        assertThat(user.getUserData()).isSameAs(data);
    }

    @Test
    void shouldNotAssociateUserDataUntilTreatmentTypeIsSet() {
        User user = new User();
        UserData data = new UserData();

        user.setUserData(data);

        assertThat(user.getUserData()).isNotSameAs(data);
    }

    @Test
    void shouldCopyProfileAndUserDataWithoutSharingTheMap() {
        User original = new User("Ayu", "ayu@example.test", "secret");
        original.setTreatmentType("CAPD");
        UserData data = new UserData();
        original.setUserData(data);

        User copy = new User(original);
        original.setTreatmentType("Transplantasi");

        assertThat(copy.getId()).isEqualTo(original.getId());
        assertThat(copy.getUsername()).isEqualTo("Ayu");
        assertThat(copy.getEmail()).isEqualTo("ayu@example.test");
        assertThat(copy.getPassword()).isEqualTo("secret");
        assertThat(copy.getUserData()).isSameAs(data);
        assertThat(copy.getTreatmentType()).isEqualTo("CAPD");
    }

    @Test
    void shouldCopyAllFieldsButPreserveTargetIdWhenCopyingIntoUser() {
        User source = new User("Ayu", "ayu@example.test", "secret");
        source.setPhoneNumber("081234");
        source.setDateOfBirth("2000-01-02");
        source.setProfileImagePath("profile.jpg");
        source.setTreatmentType("CAPD");
        UserData data = new UserData();
        source.setUserData(data);
        User target = new User("Old", "old@example.test", "old-password");
        target.setId("retained-id");

        target.copyFrom(source);

        assertThat(target.getId()).isEqualTo("retained-id");
        assertThat(target.getUsername()).isEqualTo("Ayu");
        assertThat(target.getEmail()).isEqualTo("ayu@example.test");
        assertThat(target.getPassword()).isEqualTo("secret");
        assertThat(target.getPhoneNumber()).isEqualTo("081234");
        assertThat(target.getDateOfBirth()).isEqualTo("2000-01-02");
        assertThat(target.getProfileImagePath()).isEqualTo("profile.jpg");
        assertThat(target.getUserData()).isSameAs(data);
    }
}
