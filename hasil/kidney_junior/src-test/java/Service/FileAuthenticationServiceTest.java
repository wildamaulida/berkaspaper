package Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import App.User;
import App.DataStorage;
import App.UsersFileBackup;

public class FileAuthenticationServiceTest {

    // file users.xml asli di-backup, lalu dikembalikan setelah test
    private UsersFileBackup backup = new UsersFileBackup();
    private String email;

    @BeforeEach
    void setUp() throws IOException {
        backup.backup();
        ArrayList<User> originalUsers = DataStorage.loadUsers();
        email = "auth_" + UUID.randomUUID() + "@mail.com";

        ArrayList<User> testUsers = new ArrayList<>(originalUsers);
        testUsers.add(new User("Peserta", email, "rahasia123"));
        DataStorage.saveUsers(testUsers);
    }

    @AfterEach
    void tearDown() throws IOException {
        backup.restore();
    }

    @Test
    void testLoginBerhasil() {
        FileAuthenticationService auth = new FileAuthenticationService();

        User hasil = auth.authenticate(email, "rahasia123");

        assertNotNull(hasil);
        assertEquals(email, hasil.getEmail());
    }

    @Test
    void testPasswordSalah() {
        FileAuthenticationService auth = new FileAuthenticationService();

        User hasil = auth.authenticate(email, "salah");

        assertNull(hasil);
    }

    @Test
    void testUserTidakAda() {
        FileAuthenticationService auth = new FileAuthenticationService();

        User hasil = auth.authenticate("tidakada_" + UUID.randomUUID() + "@example.com", "12345");

        assertNull(hasil);
    }
}