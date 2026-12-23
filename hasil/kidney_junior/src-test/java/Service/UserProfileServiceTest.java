package Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import App.DataStorage;
import App.User;
import App.UsersFileBackup;

public class UserProfileServiceTest {
    private UsersFileBackup backup = new UsersFileBackup();

    // testUpdateUser menulis ke users.xml, jadi di-backup lalu dikembalikan
    @BeforeEach
    void setUp() throws Exception {
        backup.backup();
    }

    @AfterEach
    void tearDown() throws Exception {
        backup.restore();
    }

    @Test
    void testGantiPasswordBerhasil() {
        UserProfileService service = new UserProfileService();
        User user = new User();
        user.setPassword("lama123");

        boolean ok = service.changePassword(user, "lama123", "baru123", "baru123");

        assertTrue(ok);
        assertEquals("baru123", user.getPassword());
    }

    @Test
    void testGantiPasswordLamaSalah() {
        UserProfileService service = new UserProfileService();
        User user = new User();
        user.setPassword("lama123");

        boolean ok = service.changePassword(user, "salah", "baru123", "baru123");

        assertFalse(ok);
        assertEquals("lama123", user.getPassword());
    }

    @Test
    void testGantiPasswordKonfirmasiBeda() {
        UserProfileService service = new UserProfileService();
        User user = new User();
        user.setPassword("lama123");

        boolean ok = service.changePassword(user, "lama123", "baru123", "beda123");

        assertFalse(ok);
        assertEquals("lama123", user.getPassword());
    }

    @Test
    void testUpdateUser() throws Exception {
        String tempEmail = "update_" + System.currentTimeMillis() + "@gmail.com";
        User user = UserService.getInstance().registerUser("tempUser", tempEmail, "pass123");

        UserProfileService service = new UserProfileService();
        user.setPassword("12345");
        service.updateUser(user);

        User tersimpan = null;
        for (User u : DataStorage.loadUsers()) {
            if (u.getEmail().equals(tempEmail)) {
                tersimpan = u;
            }
        }
        assertEquals("12345", tersimpan.getPassword());
    }
}
