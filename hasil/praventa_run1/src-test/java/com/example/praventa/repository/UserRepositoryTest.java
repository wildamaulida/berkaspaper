package com.example.praventa.repository;

import com.example.praventa.model.users.PersonalData;
import com.example.praventa.model.users.User;
import com.example.praventa.model.users.UserListWrapper;
import com.example.praventa.support.ConsoleCapture;
import com.example.praventa.utils.XmlUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class UserRepositoryTest {

    private final Path userFile = Paths.get("data", "users.xml");
    private byte[] originalContents;
    private boolean fileOriginallyExisted;

    @BeforeEach
    void preserveProjectData() throws IOException {
        fileOriginallyExisted = Files.exists(userFile);
        if (fileOriginallyExisted) {
            originalContents = Files.readAllBytes(userFile);
        }
    }

    @AfterEach
    void restoreProjectData() throws IOException {
        if (Files.isDirectory(userFile)) {
            Files.delete(userFile);
        }
        if (fileOriginallyExisted) {
            Files.write(userFile, originalContents);
        } else {
            Files.deleteIfExists(userFile);
        }
    }

    @Test
    void shouldFindUserOnlyWhenBothCredentialsMatch() throws Exception {
        // Arrange
        User expected = user(4, "maya", "maya@example.test", "correct-password");
        writeUsers(List.of(expected));

        // Act
        User found = UserRepository.findByUsernameAndPassword("maya", "correct-password");
        User wrongPassword = UserRepository.findByUsernameAndPassword("maya", "incorrect");
        User wrongUsername = UserRepository.findByUsernameAndPassword("missing", "correct-password");

        // Assert
        assertThat(found.getId()).isEqualTo(4);
        assertThat(found.getEmail()).isEqualTo("maya@example.test");
        assertThat(wrongPassword).isNull();
        assertThat(wrongUsername).isNull();
    }

    @Test
    void shouldReturnNullWhenLoginFileDoesNotExist() throws IOException {
        // Arrange
        Files.deleteIfExists(userFile);

        // Act
        User result;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            result = UserRepository.findByUsernameAndPassword("maya", "password");
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(result).isNull();
        assertThat(errorOutput).isEmpty();
    }

    @Test
    void shouldReturnNullWhenLoginXmlIsMalformed() throws IOException {
        // Arrange
        Files.writeString(userFile, "<users><user>");

        // Act
        User result;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            result = UserRepository.findByUsernameAndPassword("maya", "password");
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(result).isNull();
        assertThat(errorOutput).contains("Exception");
    }

    @Test
    void shouldLoadAllUsersFromXml() throws Exception {
        // Arrange
        User first = user(1, "first", "first@example.test", "p1");
        User second = user(2, "second", "second@example.test", "p2");
        writeUsers(List.of(first, second));

        // Act
        List<User> loadedUsers = UserRepository.loadUsers();

        // Assert
        assertThat(loadedUsers).extracting(User::getUsername).containsExactly("first", "second");
        assertThat(loadedUsers).extracting(User::getId).containsExactly(1, 2);
    }

    @Test
    void shouldReturnEmptyListWhenUserFileDoesNotExist() throws IOException {
        // Arrange
        Files.deleteIfExists(userFile);

        // Act
        List<User> loadedUsers;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            loadedUsers = UserRepository.loadUsers();
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(loadedUsers).isEmpty();
        assertThat(errorOutput).isEmpty();
    }

    @Test
    void shouldReturnEmptyListWhenUserXmlIsMalformed() throws IOException {
        // Arrange
        Files.writeString(userFile, "<users><user>");

        // Act
        List<User> loadedUsers;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            loadedUsers = UserRepository.loadUsers();
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(loadedUsers).isEmpty();
        assertThat(errorOutput).contains("Exception");
    }

    @Test
    void shouldSaveUsersAndMakeThemAvailableForLoading() {
        // Arrange
        User expected = user(12, "saved", "saved@example.test", "password");

        // Act
        boolean saved;
        String output;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            saved = UserRepository.saveUsers(List.of(expected));
            output = capture.standardOutput();
        }
        List<User> loaded = UserRepository.loadUsers();

        // Assert
        assertThat(saved).isTrue();
        assertThat(loaded).hasSize(1);
        assertThat(loaded.get(0).getUsername()).isEqualTo("saved");
        assertThat(loaded.get(0).getId()).isEqualTo(12);
        assertThat(output).contains("Data berhasil disimpan");
        assertThat(readStoredXml()).containsPattern("<users>\\s+<user>");
    }

    @Test
    void shouldReturnFalseWhenSavingToDirectoryPath() throws IOException {
        // Arrange
        Files.deleteIfExists(userFile);
        Files.createDirectory(userFile);

        // Act
        boolean saved;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            saved = UserRepository.saveUsers(List.of(user(1, "user", "u@example.test", "pw")));
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(saved).isFalse();
        assertThat(errorOutput).contains("Gagal menyimpan data ke XML", "Exception");
    }

    @Test
    void shouldRegisterFirstUserWithIdOneAndDefaultPersonalData() throws IOException {
        // Arrange
        Files.deleteIfExists(userFile);
        User newUser = user(0, "new-user", "new@example.test", "password");

        // Act
        boolean registered = UserRepository.register(newUser);
        User stored = UserRepository.loadUsers().get(0);

        // Assert
        assertThat(registered).isTrue();
        assertThat(stored.getId()).isEqualTo(1);
        assertThat(stored.getPersonalData().getGender()).isEqualTo("__");
        assertThat(stored.getPersonalData().getAge()).isEqualTo("__");
        assertThat(stored.getPersonalData().getBodyMetrics().getWeight()).isZero();
        assertThat(stored.getPersonalData().getBodyMetrics().getHeight()).isZero();
    }

    @Test
    void shouldRecoverByRegisteringWhenExistingXmlCannotBeRead() throws IOException {
        // Arrange
        Files.writeString(userFile, "<users><user>");
        User newUser = user(0, "recovered", "recovered@example.test", "pw");

        // Act
        boolean registered = UserRepository.register(newUser);
        List<User> loaded = UserRepository.loadUsers();

        // Assert
        assertThat(registered).isTrue();
        assertThat(loaded).extracting(User::getUsername).containsExactly("recovered");
    }

    @Test
    void shouldReturnFalseWhenRegistrationCannotPersistUser() throws IOException {
        // Arrange
        Files.deleteIfExists(userFile);
        Files.createDirectory(userFile);
        User newUser = user(0, "unwritable", "unwritable@example.test", "pw");

        // Act
        boolean registered = UserRepository.register(newUser);

        // Assert
        assertThat(registered).isFalse();
    }

    @Test
    void shouldAssignNextIdAndKeepProvidedPersonalDataWhenRegistering() throws Exception {
        // Arrange
        writeUsers(List.of(user(3, "existing", "existing@example.test", "pw")));
        User newUser = user(0, "next", "next@example.test", "pw");
        PersonalData personalData = new PersonalData();
        personalData.setGender("Laki-laki");
        newUser.setPersonalData(personalData);

        // Act
        boolean registered = UserRepository.register(newUser);
        List<User> storedUsers = UserRepository.loadUsers();

        // Assert
        assertThat(registered).isTrue();
        assertThat(newUser.getId()).isEqualTo(4);
        assertThat(storedUsers).extracting(User::getId).containsExactly(3, 4);
        assertThat(storedUsers.get(1).getPersonalData().getGender()).isEqualTo("Laki-laki");
    }

    @Test
    void shouldRejectUsernameDuplicateIgnoringCase() throws Exception {
        // Arrange
        writeUsers(List.of(user(1, "maya", "maya@example.test", "pw")));
        User duplicate = user(0, "MAYA", "different@example.test", "pw");

        // Act
        boolean registered;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            registered = UserRepository.register(duplicate);
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(registered).isFalse();
        assertThat(errorOutput).contains("Username atau email sudah terdaftar");
        assertThat(UserRepository.loadUsers()).extracting(User::getUsername).containsExactly("maya");
    }

    @Test
    void shouldRejectEmailDuplicateIgnoringCase() throws Exception {
        // Arrange
        writeUsers(List.of(user(1, "maya", "maya@example.test", "pw")));
        User duplicate = user(0, "different", "MAYA@EXAMPLE.TEST", "pw");

        // Act
        boolean registered;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            registered = UserRepository.register(duplicate);
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(registered).isFalse();
        assertThat(errorOutput).contains("Username atau email sudah terdaftar");
        assertThat(UserRepository.loadUsers()).extracting(User::getUsername).containsExactly("maya");
    }

    @Test
    void shouldUpdateOnlyNonNullProfileFieldsForMatchingId() throws Exception {
        // Arrange
        User existing = user(5, "old-name", "old@example.test", "pw");
        existing.setRole("user");
        writeUsers(List.of(existing));
        User update = user(5, "new-name", "new@example.test", "ignored");
        update.setPhoneNumber("08123456789");
        update.setProfilePicture("new.png");
        update.setRole("admin");

        // Act
        boolean updated = UserRepository.updateUser(update);
        User stored = UserRepository.loadUsers().get(0);

        // Assert
        assertThat(updated).isTrue();
        assertThat(stored.getUsername()).isEqualTo("new-name");
        assertThat(stored.getEmail()).isEqualTo("new@example.test");
        assertThat(stored.getPhoneNumber()).isEqualTo("08123456789");
        assertThat(stored.getProfilePicture()).isEqualTo("new.png");
        assertThat(stored.getPassword()).isEqualTo("pw");
        assertThat(stored.getRole()).isEqualTo("user");
    }

    @Test
    void shouldFindAndUpdateMatchingIdAfterEarlierUsers() throws Exception {
        // Arrange
        User first = user(2, "first", "first@example.test", "pw");
        User target = user(8, "target", "target@example.test", "pw");
        writeUsers(List.of(first, target));
        User update = new User();
        update.setId(8);
        update.setEmail("updated@example.test");

        // Act
        boolean updated = UserRepository.updateUser(update);
        List<User> stored = UserRepository.loadUsers();

        // Assert
        assertThat(updated).isTrue();
        assertThat(stored).extracting(User::getEmail)
                .containsExactly("first@example.test", "updated@example.test");
    }

    @Test
    void shouldPreserveProfileFieldsWhenUpdateValuesAreNull() throws Exception {
        // Arrange
        User existing = user(5, "name", "email@example.test", "pw");
        existing.setPhoneNumber("08111111111");
        existing.setProfilePicture("old.png");
        writeUsers(List.of(existing));
        User update = new User();
        update.setId(5);

        // Act
        boolean updated = UserRepository.updateUser(update);
        User stored = UserRepository.loadUsers().get(0);

        // Assert
        assertThat(updated).isTrue();
        assertThat(stored.getUsername()).isEqualTo("name");
        assertThat(stored.getEmail()).isEqualTo("email@example.test");
        assertThat(stored.getPhoneNumber()).isEqualTo("08111111111");
        assertThat(stored.getProfilePicture()).isEqualTo("old.png");
    }

    @Test
    void shouldReturnFalseWhenUpdatingUnknownId() throws Exception {
        // Arrange
        writeUsers(List.of(user(1, "existing", "existing@example.test", "pw")));

        // Act
        boolean updated;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            updated = UserRepository.updateUser(user(2, "new", "new@example.test", "pw"));
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(updated).isFalse();
        assertThat(errorOutput).isEmpty();
    }

    @Test
    void shouldReturnFalseWhenUpdateCannotParseXml() throws IOException {
        // Arrange
        Files.writeString(userFile, "<users><user>");

        // Act
        boolean updated;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            updated = UserRepository.updateUser(user(1, "new", "new@example.test", "pw"));
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(updated).isFalse();
        assertThat(errorOutput).contains("Exception");
    }

    @Test
    void shouldSaveSingleUserByUsernameWithoutReplacingExistingProfile() throws Exception {
        // Arrange
        User existing = user(1, "same", "same@example.test", "pw");
        existing.setRecommendation("lama");
        writeUsers(List.of(existing));
        User update = new User(99, "same", "replacement@example.test", "admin", null, null);
        update.setRecommendation("baru");

        // Act
        UserRepository.saveToXml(update);
        User stored = UserRepository.loadUsers().get(0);

        // Assert
        assertThat(stored.getId()).isEqualTo(1);
        assertThat(stored.getEmail()).isEqualTo("same@example.test");
        assertThat(stored.getRole()).isEqualTo("user");
        assertThat(stored.getRecommendation()).isEqualTo("baru");
    }

    @Test
    void shouldAddSingleUserWhenUsernameIsNotStored() throws Exception {
        // Arrange
        User added = user(2, "added", "added@example.test", "pw");
        writeUsers(List.of(user(1, "existing", "existing@example.test", "pw")));

        // Act
        UserRepository.saveToXml(added);

        // Assert
        assertThat(UserRepository.loadUsers()).extracting(User::getUsername)
                .containsExactly("existing", "added");
    }

    @Test
    void shouldLeaveXmlUnchangedWhenSingleUserArgumentIsNull() throws Exception {
        // Arrange
        writeUsers(List.of(user(1, "existing", "existing@example.test", "pw")));
        byte[] before = Files.readAllBytes(userFile);

        // Act
        UserRepository.saveToXml(null);

        // Assert
        assertThat(Files.readAllBytes(userFile)).containsExactly(before);
    }

    @Test
    void shouldNotThrowWhenSingleUserSaveCannotParseXml() throws IOException {
        // Arrange
        Files.writeString(userFile, "<users><user>");

        // Act
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            UserRepository.saveToXml(user(1, "user", "u@example.test", "pw"));
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(Files.readString(userFile)).isEqualTo("<users><user>");
        assertThat(errorOutput).contains("Exception");
    }

    private void writeUsers(List<User> users) throws Exception {
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(new ArrayList<>(users));
        XmlUtils.saveUsers(wrapper, userFile.toFile());
    }

    private String readStoredXml() {
        try {
            return Files.readString(userFile);
        } catch (IOException exception) {
            throw new AssertionError("Could not read test XML", exception);
        }
    }

    private User user(int id, String username, String email, String password) {
        User user = new User(id, username, email, "user", null, null);
        user.setPassword(password);
        return user;
    }
}
