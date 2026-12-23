package Service;

import static org.assertj.core.api.Assertions.assertThat;

import App.DataStorage;
import App.User;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class FileAuthenticationServiceTest {

    @Test
    void shouldReturnTheUserWhenCredentialsMatchExactly() throws IOException {
        FileAuthenticationService service = new FileAuthenticationService();
        User user = new User("Ayu", "ayu@example.test", "secret");
        ArrayList<User> users = new ArrayList<>();
        users.add(user);

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(users);

            assertThat(service.authenticate("ayu@example.test", "secret")).isSameAs(user);
            storage.verify(DataStorage::loadUsers);
        }
    }

    @Test
    void shouldReturnNullWhenNoStoredAccountMatchesTheCredentials() throws IOException {
        FileAuthenticationService service = new FileAuthenticationService();
        User user = new User("Ayu", "ayu@example.test", "secret");
        ArrayList<User> users = new ArrayList<>();
        users.add(user);

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenReturn(users);

            assertThat(service.authenticate("ayu@example.test", "wrong")).isNull();
            assertThat(service.authenticate("AYU@example.test", "secret")).isNull();
        }
    }

    @Test
    void shouldReturnNullWhenLoadingUsersFails() throws IOException {
        FileAuthenticationService service = new FileAuthenticationService();
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        PrintStream originalError = System.err;

        try (MockedStatic<DataStorage> storage = Mockito.mockStatic(DataStorage.class)) {
            storage.when(DataStorage::loadUsers).thenThrow(new IOException("read failed"));

            try (PrintStream capturedError = new PrintStream(errorOutput, true, StandardCharsets.UTF_8)) {
                System.setErr(capturedError);
                assertThat(service.authenticate("ayu@example.test", "secret")).isNull();
            } finally {
                System.setErr(originalError);
            }
            storage.verify(DataStorage::loadUsers);
        }

        assertThat(errorOutput.toString(StandardCharsets.UTF_8)).contains("IOException: read failed");
    }
}
