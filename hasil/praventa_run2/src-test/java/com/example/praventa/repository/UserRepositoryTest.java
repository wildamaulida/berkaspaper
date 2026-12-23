package com.example.praventa.repository;

import com.example.praventa.model.users.PersonalData;
import com.example.praventa.model.users.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserRepositoryTest {

    private final Path usersFile = Path.of("data", "users.xml").toAbsolutePath();
    private boolean originalFileExisted;
    private byte[] originalFileContents;

    @BeforeEach
    void preserveAndClearProjectUsersFile() throws Exception {
        originalFileExisted = Files.exists(usersFile);
        if (originalFileExisted) {
            originalFileContents = Files.readAllBytes(usersFile);
        }
        Files.deleteIfExists(usersFile);
    }

    @AfterEach
    void restoreProjectUsersFile() throws Exception {
        if (Files.isDirectory(usersFile)) {
            Files.delete(usersFile);
        }
        if (originalFileExisted) {
            Files.write(usersFile, originalFileContents);
        } else {
            Files.deleteIfExists(usersFile);
        }
    }

    @Test
    void shouldSaveAndLoadUsersThroughXml() throws Exception {
        // Arrange
        User user = user(4, "nara", "nara@example.test", "password");

        // Act
        CapturedOutput saveOutput = captureConsole(
                () -> assertTrue(UserRepository.saveUsers(List.of(user))));
        List<User> loadedUsers = UserRepository.loadUsers();

        // Assert
        assertTrue(saveOutput.stdout().contains("Data berhasil disimpan"));
        assertTrue(Files.readString(usersFile).lines().count() > 2);
        assertEquals(1, loadedUsers.size());
        assertEquals(4, loadedUsers.get(0).getId());
        assertEquals("nara", loadedUsers.get(0).getUsername());
        assertEquals("nara@example.test", loadedUsers.get(0).getEmail());
    }

    @Test
    void shouldReturnEmptyResultsWhenUsersFileDoesNotExist() {
        // Act
        AtomicReference<List<User>> loadedUsers = new AtomicReference<>();
        CapturedOutput loadOutput = captureConsole(() -> loadedUsers.set(UserRepository.loadUsers()));
        AtomicReference<User> matchingUser = new AtomicReference<>();
        CapturedOutput loginOutput = captureConsole(
                () -> matchingUser.set(UserRepository.findByUsernameAndPassword("nara", "password")));

        // Assert
        assertTrue(loadedUsers.get().isEmpty());
        loadedUsers.get().add(user(1, "nara", "nara@example.test", "password"));
        assertEquals(1, loadedUsers.get().size());
        assertNull(matchingUser.get());
        assertTrue(loadOutput.stderr().isEmpty());
        assertTrue(loginOutput.stderr().isEmpty());
    }

    @Test
    void shouldFindUserOnlyWhenBothCredentialsMatch() {
        // Arrange
        User expected = user(2, "nara", "nara@example.test", "password");
        assertTrue(UserRepository.saveUsers(List.of(expected)));

        // Act
        User actual = UserRepository.findByUsernameAndPassword("nara", "password");

        // Assert
        assertNotNull(actual);
        assertEquals(2, actual.getId());
        assertEquals("nara", actual.getUsername());
        assertNull(UserRepository.findByUsernameAndPassword("nara", "wrong-password"));
        assertNull(UserRepository.findByUsernameAndPassword("Nara", "password"));
    }

    @Test
    void shouldRegisterUserWithNextIdAndDefaultPersonalData() {
        // Arrange
        assertTrue(UserRepository.saveUsers(List.of(
                user(2, "first", "first@example.test", "one"),
                user(8, "second", "second@example.test", "two"))));
        User newUser = user(0, "new-user", "new@example.test", "three");

        // Act
        boolean registered = UserRepository.register(newUser);
        User savedUser = UserRepository.loadUsers().get(2);

        // Assert
        assertTrue(registered);
        assertEquals(9, newUser.getId());
        assertEquals(9, savedUser.getId());
        assertEquals("__", savedUser.getPersonalData().getGender());
        assertEquals("__", savedUser.getPersonalData().getAge());
        assertEquals(0, savedUser.getPersonalData().getBodyMetrics().getWeight());
        assertEquals(0, savedUser.getPersonalData().getBodyMetrics().getHeight());
    }

    @Test
    void shouldKeepProvidedPersonalDataWhenRegistering() {
        // Arrange
        User newUser = user(0, "nara", "nara@example.test", "password");
        PersonalData personalData = new PersonalData();
        personalData.setGender("female");
        personalData.setAge("30");
        newUser.setPersonalData(personalData);

        // Act
        boolean registered = UserRepository.register(newUser);
        User savedUser = UserRepository.loadUsers().get(0);

        // Assert
        assertTrue(registered);
        assertEquals("female", savedUser.getPersonalData().getGender());
        assertEquals("30", savedUser.getPersonalData().getAge());
    }

    @Test
    void shouldRejectDuplicateUsernameIgnoringCase() {
        // Arrange
        assertTrue(UserRepository.saveUsers(List.of(
                user(1, "nara", "first@example.test", "one"))));
        User duplicate = user(0, "NARA", "another@example.test", "two");

        // Act
        CapturedOutput output = captureConsole(() -> assertFalse(UserRepository.register(duplicate)));

        // Assert
        assertTrue(output.stderr().contains("Username atau email sudah terdaftar"));
        assertEquals(1, UserRepository.loadUsers().size());
    }

    @Test
    void shouldRejectDuplicateEmailIgnoringCase() {
        // Arrange
        assertTrue(UserRepository.saveUsers(List.of(
                user(1, "first", "nara@example.test", "one"))));
        User duplicate = user(0, "second", "NARA@example.test", "two");

        // Act
        CapturedOutput output = captureConsole(() -> assertFalse(UserRepository.register(duplicate)));

        // Assert
        assertTrue(output.stderr().contains("Username atau email sudah terdaftar"));
        assertEquals(1, UserRepository.loadUsers().size());
    }

    @Test
    void shouldUpdateOnlyNonNullProfileFieldsForMatchingId() {
        // Arrange
        User existing = user(5, "old-name", "old@example.test", "keep-password");
        existing.setPhoneNumber("old-phone");
        existing.setProfilePicture("old.png");
        assertTrue(UserRepository.saveUsers(List.of(existing)));
        User update = new User();
        update.setId(5);
        update.setUsername("new-name");
        update.setEmail("new@example.test");
        update.setPhoneNumber("new-phone");
        update.setProfilePicture("new.png");

        // Act
        boolean updated = UserRepository.updateUser(update);
        User saved = UserRepository.loadUsers().get(0);

        // Assert
        assertTrue(updated);
        assertEquals("new-name", saved.getUsername());
        assertEquals("new@example.test", saved.getEmail());
        assertEquals("new-phone", saved.getPhoneNumber());
        assertEquals("new.png", saved.getProfilePicture());
        assertEquals("keep-password", saved.getPassword());
    }

    @Test
    void shouldReturnFalseWhenUpdatingUnknownUser() {
        // Arrange
        assertTrue(UserRepository.saveUsers(List.of(user(5, "nara", "nara@example.test", "password"))));
        User update = new User();
        update.setId(99);

        // Act & Assert
        assertFalse(UserRepository.updateUser(update));
    }

    @Test
    void shouldLeaveAllProfileFieldsUnchangedWhenUpdateValuesAreNull() {
        // Arrange
        User existing = user(5, "nara", "nara@example.test", "password");
        existing.setPhoneNumber("0812");
        existing.setProfilePicture("profile.png");
        assertTrue(UserRepository.saveUsers(List.of(existing)));
        User update = new User();
        update.setId(5);

        // Act
        boolean updated = UserRepository.updateUser(update);
        User saved = UserRepository.loadUsers().get(0);

        // Assert
        assertTrue(updated);
        assertEquals("nara", saved.getUsername());
        assertEquals("nara@example.test", saved.getEmail());
        assertEquals("0812", saved.getPhoneNumber());
        assertEquals("profile.png", saved.getProfilePicture());
    }

    @Test
    void shouldReturnFalseWhenUpdatingWithNullUser() {
        // Arrange
        assertTrue(UserRepository.saveUsers(List.of(user(5, "nara", "nara@example.test", "password"))));

        // Act
        CapturedOutput output = captureConsole(() -> assertFalse(UserRepository.updateUser(null)));

        // Assert
        assertTrue(output.stderr().contains("NullPointerException"));
    }

    @Test
    void shouldSaveSingleUserByReplacingExistingRecord() {
        // Arrange
        User existing = user(5, "nara", "nara@example.test", "keep-password");
        assertTrue(UserRepository.saveUsers(List.of(existing)));
        User update = new User();
        update.setUsername("nara");
        update.setRecommendation("updated");

        // Act
        UserRepository.saveToXml(update);
        User saved = UserRepository.loadUsers().get(0);

        // Assert
        assertEquals("updated", saved.getRecommendation());
        assertEquals("nara@example.test", saved.getEmail());
        assertEquals("keep-password", saved.getPassword());
    }

    @Test
    void shouldIgnoreNullUserWhenSavingSingleUser() throws Exception {
        // Arrange
        User existing = user(5, "nara", "nara@example.test", "password");
        assertTrue(UserRepository.saveUsers(List.of(existing)));
        byte[] before = Files.readAllBytes(usersFile);

        // Act
        UserRepository.saveToXml(null);

        // Assert
        assertEquals(List.of(existing.getUsername()), UserRepository.loadUsers().stream()
                .map(User::getUsername).toList());
        assertTrue(java.util.Arrays.equals(before, Files.readAllBytes(usersFile)));
    }

    @Test
    void shouldHandleFailureWhenSavingSingleUserToDirectoryPath() throws Exception {
        // Arrange
        Files.createDirectory(usersFile);
        User user = user(1, "nara", "nara@example.test", "password");

        // Act
        CapturedOutput output = captureConsole(() -> UserRepository.saveToXml(user));

        // Assert
        assertTrue(Files.isDirectory(usersFile));
        assertTrue(output.stderr().contains("JAXBException"));
    }

    @Test
    void shouldReturnEmptyResultsWhenUsersXmlIsMalformed() throws Exception {
        // Arrange
        Files.writeString(usersFile, "<users><user>");

        // Act
        AtomicReference<List<User>> users = new AtomicReference<>();
        CapturedOutput loadOutput = captureConsole(() -> users.set(UserRepository.loadUsers()));
        AtomicReference<User> match = new AtomicReference<>();
        CapturedOutput loginOutput = captureConsole(
                () -> match.set(UserRepository.findByUsernameAndPassword("nara", "password")));

        // Assert
        assertTrue(users.get().isEmpty());
        assertNull(match.get());
        assertTrue(loadOutput.stderr().contains("SAXParseException"));
        assertTrue(loginOutput.stderr().contains("SAXParseException"));
    }

    @Test
    void shouldReturnFalseWhenUsersPathCannotBeWritten() throws Exception {
        // Arrange
        Files.createDirectory(usersFile);

        // Act
        CapturedOutput output = captureConsole(
                () -> assertFalse(UserRepository.saveUsers(
                        List.of(user(1, "nara", "nara@example.test", "password")))));

        // Assert
        assertTrue(output.stderr().contains("Gagal menyimpan data ke XML"));
        assertTrue(output.stderr().contains("JAXBException"));
    }

    @Test
    void shouldReturnFalseWhenRegisterCannotWriteUsersFile() throws Exception {
        // Arrange
        Files.createDirectory(usersFile);
        User newUser = user(0, "nara", "nara@example.test", "password");

        // Act
        CapturedOutput output = captureConsole(() -> assertFalse(UserRepository.register(newUser)));

        // Assert
        assertTrue(output.stderr().contains("Gagal menyimpan data ke XML"));
    }

    @Test
    void shouldAllowRepositoryConstruction() {
        // Arrange & Act
        UserRepository repository = new UserRepository();

        // Assert
        assertNotNull(repository);
    }

    private static User user(int id, String username, String email, String password) {
        User user = new User(id, username, email, "user", null, null);
        user.setPassword(password);
        return user;
    }

    private static CapturedOutput captureConsole(Runnable action) {
        ByteArrayOutputStream stdout = new ByteArrayOutputStream();
        ByteArrayOutputStream stderr = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        PrintStream originalErr = System.err;
        try (PrintStream capturedOut = new PrintStream(stdout, true, StandardCharsets.UTF_8);
             PrintStream capturedErr = new PrintStream(stderr, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            System.setErr(capturedErr);
            action.run();
        } finally {
            System.setOut(originalOut);
            System.setErr(originalErr);
        }
        return new CapturedOutput(stdout.toString(StandardCharsets.UTF_8), stderr.toString(StandardCharsets.UTF_8));
    }

    private record CapturedOutput(String stdout, String stderr) {}
}
