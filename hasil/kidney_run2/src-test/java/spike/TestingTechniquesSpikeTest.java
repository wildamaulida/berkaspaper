package spike;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;

import App.DataStorage;
import App.User;
import Model.DailyCairanSummary;
import Service.UserProfileService;
import Service.UserService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

class TestingTechniquesSpikeTest {

    @Test
    void shouldReturnNoFluidDifferenceForHemodialysis() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 1, 2), 125.0, 0.0, "Hemodialisis");

        assertThat(summary.getSelisih()).isNaN();
        assertThat(summary.getSelisihFormatted()).isEqualTo("-");
    }

    @Test
    void shouldDelegateUserUpdateToUserService() throws IOException {
        User user = new User("Ayu", "ayu@example.test", "secret");
        UserService delegate = mock(UserService.class);

        try (MockedStatic<UserService> userService = mockStatic(UserService.class)) {
            userService.when(UserService::getInstance).thenReturn(delegate);

            new UserProfileService().updateUser(user);

            verify(delegate).updateUser(user);
        }
    }

    @Test
    void shouldRoundTripUsersThroughXmlStorage() throws IOException {
        try (UsersFileSnapshot ignored = new UsersFileSnapshot()) {
            User expected = new User("Ayu", "ayu@example.test", "secret");
            ArrayList<User> users = new ArrayList<>();
            users.add(expected);

            DataStorage.saveUsers(users);

            assertThat(DataStorage.loadUsers())
                    .extracting(User::getUsername, User::getEmail, User::getPassword)
                    .containsExactly(org.assertj.core.groups.Tuple.tuple("Ayu", "ayu@example.test", "secret"));
        }
    }

    private static final class UsersFileSnapshot implements AutoCloseable {
        private final Path directory = Paths.get("src", "database");
        private final Path file = directory.resolve("users.xml");
        private final boolean directoryExisted = Files.exists(directory);
        private final boolean fileExisted = Files.exists(file);
        private final byte[] originalContents;

        private UsersFileSnapshot() throws IOException {
            originalContents = fileExisted ? Files.readAllBytes(file) : null;
        }

        @Override
        public void close() throws IOException {
            if (fileExisted) {
                Files.write(file, originalContents);
            } else {
                Files.deleteIfExists(file);
            }
            if (!directoryExisted && Files.exists(directory)) {
                Files.delete(directory);
            }
        }
    }
}
