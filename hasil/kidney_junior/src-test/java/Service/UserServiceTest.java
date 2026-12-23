package Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import App.DataStorage;
import App.SessionManager;
import App.User;
import App.UsersFileBackup;

public class UserServiceTest {
    private UsersFileBackup backup = new UsersFileBackup();

    // registerUser menulis ke users.xml, jadi di-backup lalu dikembalikan
    @BeforeEach
    void setUp() throws Exception {
        backup.backup();
    }

    @AfterEach
    void tearDown() throws Exception {
        backup.restore();
        SessionManager.getInstance().clearSession();
    }

    @Test
    void testSingletonInstance() {
        UserService s1 = UserService.getInstance();
        UserService s2 = UserService.getInstance();

        assertNotNull(s1);
        assertSame(s1, s2);
    }

    @Test
    void testRegisterUserBaru() throws Exception {
        UserService service = UserService.getInstance();
        String email = "_tes" + System.currentTimeMillis() + "@gmail.com";
        int jumlahAwal = DataStorage.loadUsers().size();

        User baru = service.registerUser("peserta", email, "pass123");

        assertNotNull(baru);
        assertEquals("peserta", baru.getUsername());
        assertEquals(email, baru.getEmail());
        assertEquals("assets/profile.jpg", baru.getProfileImagePath());
        assertEquals(jumlahAwal + 1, DataStorage.loadUsers().size());
    }

    @Test
    void testRegisterEmailKembar() throws Exception {
        UserService service = UserService.getInstance();
        String email = "kembar_" + System.currentTimeMillis() + "@gmail.com";
        service.registerUser("user1", email, "pass123");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            service.registerUser("user2", email, "pass456");
        });
        assertEquals("Email sudah terdaftar", ex.getMessage());
    }

    @Test
    void testUpdateUserMasukSession() throws Exception {
        UserService service = UserService.getInstance();
        String email = "upd_" + System.currentTimeMillis() + "@gmail.com";
        User user = service.registerUser("peserta", email, "pass123");

        user.setUsername("peserta baru");
        service.updateUser(user);

        User diSession = SessionManager.getInstance().getCurrentUser();
        assertEquals("peserta baru", diSession.getUsername());
        assertEquals(email, diSession.getEmail());
    }

    @Test
    void testUpdateUserEmailTidakTerdaftar() throws Exception {
        UserService service = UserService.getInstance();
        int jumlahAwal = DataStorage.loadUsers().size();

        service.updateUser(new User("asing", "tidakada_" + System.currentTimeMillis() + "@gmail.com", "x"));

        assertEquals(jumlahAwal, DataStorage.loadUsers().size());
    }
}
