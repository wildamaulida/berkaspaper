package Service;

import static org.assertj.core.api.Assertions.assertThat;

import App.User;
import java.io.IOException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@ResourceLock("src/database/users.xml")
class FileAuthenticationServiceTest extends UserFileTestSupport {

    @Test
    void shouldReturnExactMatchingUser_whenCredentialsMatch() throws IOException {
        // Arrange
        User expected = new User("Ayu", "ayu@example.test", "secret");
        storeUsers(expected);

        // Act
        User actual = new FileAuthenticationService().authenticate("ayu@example.test", "secret");

        // Assert
        assertThat(actual.getId()).isEqualTo(expected.getId());
        assertThat(actual.getUsername()).isEqualTo("Ayu");
        assertThat(actual.getEmail()).isEqualTo("ayu@example.test");
    }

    @ParameterizedTest
    @MethodSource("invalidCredentials")
    void shouldReturnNull_whenCredentialsDoNotMatch(String email, String password) throws IOException {
        // Arrange
        storeUsers(new User("Ayu", "ayu@example.test", "secret"));

        // Act
        User actual = new FileAuthenticationService().authenticate(email, password);

        // Assert
        assertThat(actual).isNull();
    }

    @Test
    void shouldReturnNull_whenNoUsersAreStored() throws IOException {
        // Arrange
        storeUsers();

        // Act
        User actual = new FileAuthenticationService().authenticate("ayu@example.test", "secret");

        // Assert
        assertThat(actual).isNull();
    }

    private static Stream<Arguments> invalidCredentials() {
        return Stream.of(
                Arguments.of("other@example.test", "secret"),
                Arguments.of("ayu@example.test", "wrong"));
    }
}
