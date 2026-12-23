package Service;

import App.DataStorage;
import App.User;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

abstract class UserFileTestSupport {

    private static final Path USERS_FILE = Paths.get("src", "database", "users.xml");
    private boolean fileExisted;
    private byte[] originalContents;

    @BeforeEach
    void preserveUsersFile() throws IOException {
        fileExisted = Files.exists(USERS_FILE);
        originalContents = fileExisted ? Files.readAllBytes(USERS_FILE) : null;
    }

    @AfterEach
    void restoreUsersFile() throws IOException {
        if (fileExisted) {
            Files.write(USERS_FILE, originalContents);
        } else {
            Files.deleteIfExists(USERS_FILE);
        }
    }

    protected final void storeUsers(User... users) throws IOException {
        DataStorage.saveUsers(new ArrayList<>(Arrays.asList(users)));
    }

    protected final ArrayList<User> loadUsers() throws IOException {
        return DataStorage.loadUsers();
    }
}
