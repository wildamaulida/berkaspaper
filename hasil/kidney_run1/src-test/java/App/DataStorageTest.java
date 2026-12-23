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
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class DataStorageTest {
    private static final Path USERS_FILE = Paths.get("src", "database", "users.xml");
    private byte[] originalContents;
    private boolean fileExisted;

    @BeforeEach
    void preserveExistingUserData() throws IOException {
        fileExisted = Files.exists(USERS_FILE);
        originalContents = fileExisted ? Files.readAllBytes(USERS_FILE) : null;
    }

    @AfterEach
    void restoreExistingUserData() throws IOException {
        if (fileExisted) {
            Files.write(USERS_FILE, originalContents);
        } else {
            Files.deleteIfExists(USERS_FILE);
        }
    }

    @Test
    void shouldPersistAndReloadUsersThroughJaxb() throws IOException {
        User user = new User("Ayu", "ayu@example.test", "secret");
        user.setId("user-1");
        ArrayList<User> users = new ArrayList<>();
        users.add(user);

        DataStorage.saveUsers(users);
        ArrayList<User> loaded = DataStorage.loadUsers();

        assertThat(loaded).hasSize(1);
        assertThat(loaded.get(0).getId()).isEqualTo("user-1");
        assertThat(loaded.get(0).getUsername()).isEqualTo("Ayu");
        assertThat(loaded.get(0).getEmail()).isEqualTo("ayu@example.test");
        assertThat(loaded.get(0).getPassword()).isEqualTo("secret");
        assertThat(Files.readString(USERS_FILE)).contains("\n<users>");
    }

    @Test
    void shouldCreateAnEmptyStoreWhenTheUsersFileIsMissing() throws IOException {
        Files.deleteIfExists(USERS_FILE);

        assertThat(DataStorage.loadUsers()).isEmpty();
        assertThat(Files.exists(USERS_FILE)).isTrue();
        assertThat(DataStorage.loadUsers()).isEmpty();
    }

    @Test
    void shouldReplaceAnEmptyUsersFileWithAValidEmptyStore() throws IOException {
        Files.write(USERS_FILE, new byte[0]);

        assertThat(DataStorage.loadUsers()).isEmpty();
        assertThat(Files.size(USERS_FILE)).isGreaterThan(0);
    }

    @Test
    void shouldReturnNoUsersWhenTheXmlCannotBeParsed() throws IOException {
        Files.writeString(USERS_FILE, "<users><user>");
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        PrintStream originalError = System.err;

        try (PrintStream capturedError = new PrintStream(errorOutput, true, StandardCharsets.UTF_8)) {
            System.setErr(capturedError);
            assertThat(DataStorage.loadUsers()).isEmpty();
        } finally {
            System.setErr(originalError);
        }

        assertThat(errorOutput.toString(StandardCharsets.UTF_8)).contains("UnmarshalException");
    }

    @Test
    void shouldExposeUsersThroughTheJaxbWrapper() {
        User user = new User("Ayu", "ayu@example.test", "secret");
        ArrayList<User> users = new ArrayList<>();
        users.add(user);
        UserListWrapper wrapper = new UserListWrapper();

        wrapper.setUsers(users);

        assertThat(wrapper.getUsers()).containsExactly(user);
    }

    @Test
    void shouldHandleJaxbInitializationFailureWhenSaving() throws IOException {
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        PrintStream originalError = System.err;
        try (MockedStatic<JAXBContext> jaxb = Mockito.mockStatic(JAXBContext.class)) {
            jaxb.when(() -> JAXBContext.newInstance(UserListWrapper.class))
                    .thenThrow(new JAXBException("marshal setup failed"));

            try (PrintStream capturedError = new PrintStream(errorOutput, true, StandardCharsets.UTF_8)) {
                System.setErr(capturedError);
                DataStorage.saveUsers(new ArrayList<>());
            } finally {
                System.setErr(originalError);
            }

            jaxb.verify(() -> JAXBContext.newInstance(UserListWrapper.class));
        }
        assertThat(errorOutput.toString(StandardCharsets.UTF_8)).contains("marshal setup failed");
    }
}
