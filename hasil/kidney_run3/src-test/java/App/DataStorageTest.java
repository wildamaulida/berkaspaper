package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceAccessMode;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

@ResourceLock("src/database/users.xml")
@ResourceLock(value = Resources.SYSTEM_ERR, mode = ResourceAccessMode.READ_WRITE)
class DataStorageTest {

    private static final Path USERS_FILE = Paths.get("src", "database", "users.xml");
    private boolean fileExisted;
    private byte[] originalContents;

    @BeforeEach
    void preserveExistingUsersFile() throws IOException {
        fileExisted = Files.exists(USERS_FILE);
        originalContents = fileExisted ? Files.readAllBytes(USERS_FILE) : null;
    }

    @AfterEach
    void restoreExistingUsersFile() throws IOException {
        if (fileExisted) {
            Files.write(USERS_FILE, originalContents);
        } else {
            Files.deleteIfExists(USERS_FILE);
        }
    }

    @Test
    void shouldSaveAndLoadUsersThroughXml() throws IOException {
        // Arrange
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("Test User", "test@example.test", "password"));

        // Act
        DataStorage.saveUsers(users);
        ArrayList<User> loadedUsers = DataStorage.loadUsers();

        // Assert
        assertThat(loadedUsers).hasSize(1);
        assertThat(loadedUsers.get(0).getUsername()).isEqualTo("Test User");
        assertThat(loadedUsers.get(0).getEmail()).isEqualTo("test@example.test");
        assertThat(loadedUsers.get(0).getPassword()).isEqualTo("password");
        String xml = new String(Files.readAllBytes(USERS_FILE), StandardCharsets.UTF_8);
        assertThat(xml).contains("\n");
    }

    @Test
    void shouldCreateEmptyUsersFile_whenFileIsMissing() throws IOException {
        // Arrange
        Files.deleteIfExists(USERS_FILE);

        // Act
        ArrayList<User> users = DataStorage.loadUsers();

        // Assert
        assertThat(users).isEmpty();
        assertThat(Files.size(USERS_FILE)).isPositive();
    }

    @Test
    void shouldInitializeEmptyUsers_whenFileHasNoContents() throws IOException {
        // Arrange
        Files.write(USERS_FILE, new byte[0]);

        // Act
        ArrayList<User> users = DataStorage.loadUsers();

        // Assert
        assertThat(users).isEmpty();
        assertThat(Files.size(USERS_FILE)).isPositive();
    }

    @Test
    void shouldReturnEmptyList_whenStoredXmlIsMalformed() throws IOException {
        // Arrange
        Files.write(USERS_FILE, "<users><user>".getBytes(StandardCharsets.UTF_8));

        // Act
        AtomicReference<ArrayList<User>> loadedUsers = new AtomicReference<>();
        String errorOutput = captureErrorOutput(() -> loadedUsers.set(DataStorage.loadUsers()));

        // Assert
        assertThat(loadedUsers.get()).isEmpty();
        assertThat(errorOutput).contains("UnmarshalException");
    }

    @Test
    void shouldCreateDatabaseDirectoryWhenSavingWithoutOne() throws IOException {
        // Arrange
        Path databaseDirectory = USERS_FILE.getParent();
        Path backupParent = Files.createTempDirectory(databaseDirectory.getParent(), "database-backup-");
        Path backupDirectory = backupParent.resolve(databaseDirectory.getFileName());
        Files.move(databaseDirectory, backupDirectory);

        try {
            // Act
            DataStorage.saveUsers(new ArrayList<>());

            // Assert
            assertThat(Files.isDirectory(databaseDirectory)).isTrue();
            assertThat(Files.size(USERS_FILE)).isPositive();
        } finally {
            Files.deleteIfExists(USERS_FILE);
            Files.deleteIfExists(databaseDirectory);
            Files.move(backupDirectory, databaseDirectory);
            Files.delete(backupParent);
        }
    }

    @Test
    void shouldNotThrow_whenSavingCannotWriteToUsersFile() throws IOException {
        // Arrange
        Files.deleteIfExists(USERS_FILE);
        Files.createDirectory(USERS_FILE);

        try {
            // Act
            String errorOutput = captureErrorOutput(() -> DataStorage.saveUsers(new ArrayList<>()));

            // Assert
            assertThat(Files.isDirectory(USERS_FILE)).isTrue();
            assertThat(errorOutput).contains("JAXBException");
        } finally {
            Files.deleteIfExists(USERS_FILE);
        }
    }

    private String captureErrorOutput(IoAction action) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalError = System.err;
        try (PrintStream capturedError = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setErr(capturedError);
            action.run();
        } finally {
            System.setErr(originalError);
        }
        return output.toString(StandardCharsets.UTF_8);
    }

    @FunctionalInterface
    private interface IoAction {
        void run() throws IOException;
    }
}
