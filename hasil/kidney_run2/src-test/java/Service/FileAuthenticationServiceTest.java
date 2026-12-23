package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mockStatic;

import App.DataStorage;
import App.User;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.MockedStatic;
import support.StandardErrorCapture;
import support.UsersFileFixture;

class FileAuthenticationServiceTest {
    private UsersFileFixture fixture;

    @BeforeEach
    void preserveAndClearUsersFile() throws IOException {
        fixture = new UsersFileFixture();
        DataStorage.saveUsers(new ArrayList<>());
    }

    @AfterEach
    void restoreUsersFile() throws IOException {
        fixture.close();
    }

    @Test
    void shouldAuthenticateMatchingCredentialsFromStoredUsers() throws IOException {
        User first = new User("Budi", "budi@example.test", "first-password");
        User expected = new User("Ayu", "ayu@example.test", "secret");
        DataStorage.saveUsers(new ArrayList<>(Arrays.asList(first, expected)));

        User authenticated = new FileAuthenticationService().authenticate("ayu@example.test", "secret");

        assertThat(authenticated).isNotNull();
        assertThat(authenticated.getUsername()).isEqualTo("Ayu");
        assertThat(authenticated.getEmail()).isEqualTo("ayu@example.test");
        assertThat(authenticated.getPassword()).isEqualTo("secret");
    }

    @ParameterizedTest
    @CsvSource({"ayu@example.test, wrong", "AYU@example.test, secret"})
    void shouldRejectCredentialsThatDoNotExactlyMatch(String email, String password) throws IOException {
        DataStorage.saveUsers(new ArrayList<>(
                Arrays.asList(new User("Ayu", "ayu@example.test", "secret"))));

        User authenticated = new FileAuthenticationService().authenticate(email, password);

        assertThat(authenticated).isNull();
    }

    @Test
    void shouldReturnNullWhenNoUsersAreStored() {
        assertThat(new FileAuthenticationService().authenticate("ayu@example.test", "secret")).isNull();
    }

    @Test
    void shouldReturnNullWhenUsersCannotBeRead() throws IOException {
        try (MockedStatic<DataStorage> storage = mockStatic(DataStorage.class);
                StandardErrorCapture errorOutput = new StandardErrorCapture()) {
            storage.when(DataStorage::loadUsers).thenThrow(new IOException("storage unavailable"));

            assertThat(new FileAuthenticationService().authenticate("ayu@example.test", "secret")).isNull();
            assertThat(errorOutput.output()).contains("storage unavailable");
        }
    }
}
