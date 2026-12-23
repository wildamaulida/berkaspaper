package com.example.praventa.repository;

import com.example.praventa.model.users.BodyMetrics;
import com.example.praventa.model.users.PersonalData;
import com.example.praventa.model.questionnaire.QuestionnaireResult;
import com.example.praventa.model.users.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceAccessMode;
import org.junit.jupiter.api.parallel.ResourceLock;

import java.io.IOException;
import java.util.AbstractList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@ResourceLock(value = "project-user-data", mode = ResourceAccessMode.READ_WRITE)
class UserRepositoryTest {

    private final Path dataFile = Path.of("data", "users.xml");
    private byte[] originalFile;

    @BeforeEach
    void preserveProjectData() throws IOException {
        originalFile = Files.readAllBytes(dataFile);
    }

    @AfterEach
    void restoreProjectData() throws IOException {
        Files.write(dataFile, originalFile);
    }

    @Test
    void shouldLoadPersistedUsers() {
        List<User> users = UserRepository.loadUsers();

        assertThat(users).isNotEmpty();
        assertThat(users).allSatisfy(user -> assertThat(user.getId()).isNotNegative());
    }

    @Test
    void shouldReturnEmptyResultsWhenTheProjectFileDoesNotExist() throws IOException {
        Files.delete(dataFile);

        assertThat(UserRepository.loadUsers()).isEmpty();
        assertThat(UserRepository.findByUsernameAndPassword("missing", "missing")).isNull();

        User firstUser = new User();
        firstUser.setUsername("first-user");
        firstUser.setEmail("first-user@example.test");
        assertThat(UserRepository.register(firstUser)).isTrue();
        assertThat(firstUser.getId()).isEqualTo(1);
        List<User> loaded = UserRepository.loadUsers();
        assertThat(loaded).hasSize(1);
        assertThat(loaded.get(0).getId()).isEqualTo(1);
        assertThat(loaded.get(0).getUsername()).isEqualTo("first-user");
    }

    @Test
    void shouldFindUserWithMatchingUsernameAndPassword() {
        User storedUser = userWithCredentials();

        User found = UserRepository.findByUsernameAndPassword(
                storedUser.getUsername(), storedUser.getPassword());

        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(storedUser.getId());
        assertThat(found.getUsername()).isEqualTo(storedUser.getUsername());
    }

    @Test
    void shouldReturnNullWhenPasswordDoesNotMatch() {
        User storedUser = userWithCredentials();

        User found = UserRepository.findByUsernameAndPassword(
                storedUser.getUsername(), storedUser.getPassword() + "-wrong");

        assertThat(found).isNull();
    }

    @Test
    void shouldRejectDuplicateUsernameAndEmailWithoutChangingData() {
        User storedUser = userWithContactDetails();
        User duplicateUsername = new User();
        duplicateUsername.setUsername(storedUser.getUsername());
        duplicateUsername.setEmail("new-email-for-duplicate@example.test");
        User duplicateEmail = new User();
        duplicateEmail.setUsername("new-username-for-duplicate");
        duplicateEmail.setEmail(storedUser.getEmail());

        assertThat(UserRepository.register(duplicateUsername)).isFalse();
        assertThat(UserRepository.register(duplicateEmail)).isFalse();
    }

    @Test
    void shouldRegisterNewUserWithNextIdAndDefaultPersonalData() throws IOException {
        List<User> users = UserRepository.loadUsers();
        int nextId = users.stream().mapToInt(User::getId).max().orElse(0) + 1;
        Set<String> usernames = new HashSet<>();
        Set<String> emails = new HashSet<>();
        users.forEach(user -> {
            usernames.add(user.getUsername());
            emails.add(user.getEmail());
        });
        String suffix = Integer.toString(users.size());
        String username = uniqueValue("__test_register_" + suffix, usernames);
        String email = uniqueValue("__test_register_" + suffix + "@example.test", emails);
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);

        assertThat(UserRepository.register(newUser)).isTrue();
        assertThat(Files.readString(dataFile)).contains("\n    <user>");

        User saved = UserRepository.loadUsers().stream()
                .filter(user -> username.equals(user.getUsername()))
                .findFirst()
                .orElseThrow();
        assertThat(saved.getId()).isEqualTo(nextId);
        assertThat(saved.getPersonalData().getGender()).isEqualTo("__");
        assertThat(saved.getPersonalData().getAge()).isEqualTo("__");
        assertThat(saved.getPersonalData().getBodyMetrics().getWeight()).isZero();
        assertThat(saved.getPersonalData().getBodyMetrics().getHeight()).isZero();
    }

    @Test
    void shouldReturnFalseWhenRegistrationCannotBeSerialized() {
        Set<String> usernames = new HashSet<>();
        Set<String> emails = new HashSet<>();
        UserRepository.loadUsers().forEach(user -> {
            usernames.add(user.getUsername());
            emails.add(user.getEmail());
        });
        String suffix = Integer.toString(usernames.size());
        User newUser = new User();
        newUser.setUsername(uniqueValue("__test_failed_register_" + suffix, usernames));
        newUser.setEmail(uniqueValue("__test_failed_register_" + suffix + "@example.test", emails));
        List<QuestionnaireResult> unreadableResults = new AbstractList<>() {
            @Override
            public QuestionnaireResult get(int index) {
                throw new IllegalStateException("Unable to read test questionnaire");
            }

            @Override
            public int size() {
                return 1;
            }
        };
        newUser.setQuestionnaireResults(unreadableResults);

        assertThat(UserRepository.register(newUser)).isFalse();
    }

    @Test
    void shouldPreserveProvidedPersonalDataWhenRegistering() {
        Set<String> usernames = new HashSet<>();
        Set<String> emails = new HashSet<>();
        UserRepository.loadUsers().forEach(user -> {
            usernames.add(user.getUsername());
            emails.add(user.getEmail());
        });
        String suffix = Integer.toString(usernames.size());
        User newUser = new User();
        newUser.setUsername(uniqueValue("__test_existing_personal_" + suffix, usernames));
        newUser.setEmail(uniqueValue("__test_existing_personal_" + suffix + "@example.test", emails));
        PersonalData personalData = new PersonalData();
        personalData.setGender("Perempuan");
        personalData.setAge("31");
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(54);
        metrics.setHeight(160);
        personalData.setBodyMetrics(metrics);
        newUser.setPersonalData(personalData);

        assertThat(UserRepository.register(newUser)).isTrue();

        User saved = UserRepository.loadUsers().stream()
                .filter(user -> newUser.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElseThrow();
        assertThat(saved.getPersonalData().getGender()).isEqualTo("Perempuan");
        assertThat(saved.getPersonalData().getAge()).isEqualTo("31");
        assertThat(saved.getPersonalData().getBodyMetrics().getWeight()).isEqualTo(54);
    }

    @Test
    void shouldReturnFalseWhenUpdatingUnknownId() {
        List<User> users = UserRepository.loadUsers();
        Set<Integer> ids = new HashSet<>();
        users.forEach(user -> ids.add(user.getId()));
        int missingId = Integer.MIN_VALUE;
        while (ids.contains(missingId)) {
            missingId++;
        }
        User update = new User();
        update.setId(missingId);

        assertThat(UserRepository.updateUser(update)).isFalse();
    }

    @Test
    void shouldSaveMatchingUserChangesWithoutReplacingOtherFields() {
        User storedUser = userWithCredentials();
        String originalPassword = storedUser.getPassword();
        User update = new User();
        update.setId(storedUser.getId());
        update.setUsername("updated-test-username");
        update.setEmail("updated-test@example.test");
        update.setPhoneNumber("000000");
        update.setProfilePicture("updated.png");

        assertThat(UserRepository.updateUser(update)).isTrue();

        User saved = UserRepository.loadUsers().stream()
                .filter(user -> user.getId() == storedUser.getId())
                .findFirst()
                .orElseThrow();
        assertThat(saved.getUsername()).isEqualTo("updated-test-username");
        assertThat(saved.getEmail()).isEqualTo("updated-test@example.test");
        assertThat(saved.getPhoneNumber()).isEqualTo("000000");
        assertThat(saved.getProfilePicture()).isEqualTo("updated.png");
        assertThat(saved.getPassword()).isEqualTo(originalPassword);
    }

    @Test
    void shouldPreserveEachExistingProfileFieldWhenItsUpdateIsNull() {
        User storedUser = userWithCredentials();
        User update = new User();
        update.setId(storedUser.getId());

        assertThat(UserRepository.updateUser(update)).isTrue();

        User saved = UserRepository.loadUsers().stream()
                .filter(user -> user.getId() == storedUser.getId())
                .findFirst()
                .orElseThrow();
        assertThat(saved.getUsername()).isEqualTo(storedUser.getUsername());
        assertThat(saved.getEmail()).isEqualTo(storedUser.getEmail());
        assertThat(saved.getPhoneNumber()).isEqualTo(storedUser.getPhoneNumber());
        assertThat(saved.getProfilePicture()).isEqualTo(storedUser.getProfilePicture());
    }

    @Test
    void shouldReturnFalseWhenUpdateInputIsNull() {
        assertThat(UserRepository.updateUser(null)).isFalse();
    }

    @Test
    void shouldReturnFalseWhenUserCannotBeSerialized() {
        List<User> users = new AbstractList<>() {
            @Override
            public User get(int index) {
                throw new IllegalStateException("Unable to read test user");
            }

            @Override
            public int size() {
                return 1;
            }
        };

        assertThat(UserRepository.saveUsers(users)).isFalse();
    }

    @Test
    void shouldReturnEmptyResultsWhenTheProjectXmlIsMalformed() throws IOException {
        Files.write(dataFile, "<users><user>".getBytes(java.nio.charset.StandardCharsets.UTF_8));

        List<User> recovered = UserRepository.loadUsers();

        assertThat(recovered).isEmpty();
        recovered.add(new User());
        assertThat(recovered).hasSize(1);
        assertThat(UserRepository.findByUsernameAndPassword("missing", "missing")).isNull();
        UserRepository.saveToXml(new User());
    }

    @Test
    void shouldSaveUpdatedUserAndIgnoreNullUpdate() {
        User storedUser = userWithCredentials();
        User update = new User();
        update.setUsername(storedUser.getUsername());
        update.setRecommendation("Rekomendasi Tidur\n- Konsisten");

        UserRepository.saveToXml(update);
        User saved = UserRepository.loadUsers().stream()
                .filter(user -> user.getId() == storedUser.getId())
                .findFirst()
                .orElseThrow();
        assertThat(saved.getRecommendation()).isEqualTo("Rekomendasi Tidur\n- Konsisten");

        UserRepository.saveToXml(null);

        assertThat(UserRepository.loadUsers()).isNotEmpty();
    }

    private User userWithCredentials() {
        return UserRepository.loadUsers().stream()
                .filter(user -> user.getUsername() != null && user.getPassword() != null)
                .reduce((first, next) -> next)
                .orElseThrow(() -> new AssertionError("Project users.xml needs a user with credentials"));
    }

    private User userWithContactDetails() {
        return UserRepository.loadUsers().stream()
                .filter(user -> user.getUsername() != null && user.getEmail() != null)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Project users.xml needs a user with contact details"));
    }

    private String uniqueValue(String base, Set<String> existing) {
        String candidate = base;
        int suffix = 1;
        while (existing.contains(candidate)) {
            candidate = base + suffix++;
        }
        return candidate;
    }
}
