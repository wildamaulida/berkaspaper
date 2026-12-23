package App;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import support.StandardErrorCapture;
import support.UsersFileFixture;

class DataStorageTest {

    @Test
    void shouldCreateAnEmptyStoreWhenUsersFileDoesNotExist() throws IOException {
        try (UsersFileFixture fixture = new UsersFileFixture()) {
            fixture.deleteUsersFile();

            assertThat(DataStorage.loadUsers()).isEmpty();
            assertThat(Files.size(fixture.usersFile())).isGreaterThan(0);
        }
    }

    @Test
    void shouldReplaceAnEmptyFileWithAnEmptyXmlStore() throws IOException {
        try (UsersFileFixture fixture = new UsersFileFixture()) {
            fixture.writeRawXml("");

            assertThat(DataStorage.loadUsers()).isEmpty();
            assertThat(Files.size(fixture.usersFile())).isGreaterThan(0);
        }
    }

    @Test
    void shouldReturnAnEmptyListWhenTheXmlHasNoUserElements() throws IOException {
        try (UsersFileFixture fixture = new UsersFileFixture()) {
            fixture.writeRawXml("<users/>");

            assertThat(DataStorage.loadUsers()).isEmpty();
        }
    }

    @Test
    void shouldReturnAnEmptyListWhenTheXmlIsMalformed() throws IOException {
        try (UsersFileFixture fixture = new UsersFileFixture();
                StandardErrorCapture errorOutput = new StandardErrorCapture()) {
            fixture.writeRawXml("<users><user>");

            assertThat(DataStorage.loadUsers()).isEmpty();
            assertThat(errorOutput.output()).contains("UnmarshalException");
        }
    }

    @Test
    void shouldSaveAndLoadUsers() throws IOException {
        try (UsersFileFixture ignored = new UsersFileFixture()) {
            User expected = new User("Ayu", "ayu@example.test", "secret");
            ArrayList<User> users = new ArrayList<>();
            users.add(expected);

            DataStorage.saveUsers(users);

            assertThat(Files.readAllLines(ignored.usersFile())).hasSizeGreaterThan(1);
            assertThat(DataStorage.loadUsers())
                    .extracting(User::getUsername, User::getEmail, User::getPassword)
                    .containsExactly(org.assertj.core.groups.Tuple.tuple("Ayu", "ayu@example.test", "secret"));
        }
    }

    @Test
    void shouldCreateMissingDatabaseDirectoryBeforeLoadingAndSaving() throws IOException {
        try (UsersFileFixture ignored = new UsersFileFixture()) {
            User expected = new User("Ayu", "ayu@example.test", "secret");
            ArrayList<User> users = new ArrayList<>();
            users.add(expected);
            DataStorage.saveUsers(users);
            Path databaseDirectory = Paths.get("src", "database");

            try (MockedStatic<Files> fileOperations = mockStatic(Files.class, CALLS_REAL_METHODS)) {
                fileOperations.when(() -> Files.exists(databaseDirectory)).thenReturn(false);
                fileOperations.when(() -> Files.createDirectories(databaseDirectory))
                        .thenReturn(databaseDirectory);
                fileOperations.clearInvocations();

                assertThat(DataStorage.loadUsers())
                        .extracting(User::getEmail)
                        .containsExactly("ayu@example.test");
                DataStorage.saveUsers(users);

                fileOperations.verify(
                        () -> Files.createDirectories(databaseDirectory), times(2));
            }
        }
    }

    @Test
    void shouldNotThrowWhenJaxbCannotBeInitializedForSaving() throws IOException {
        try (UsersFileFixture ignored = new UsersFileFixture();
                MockedStatic<JAXBContext> jaxbContext = mockStatic(JAXBContext.class);
                StandardErrorCapture errorOutput = new StandardErrorCapture()) {
            jaxbContext.when(() -> JAXBContext.newInstance(UserListWrapper.class))
                    .thenThrow(new JAXBException("marshal unavailable"));

            assertThatCode(() -> DataStorage.saveUsers(new ArrayList<>())).doesNotThrowAnyException();
            assertThat(errorOutput.output()).contains("marshal unavailable");
        }
    }
}
