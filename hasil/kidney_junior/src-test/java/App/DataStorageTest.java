package App;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import HasilLab.LabResult;

public class DataStorageTest {
    private Path usersFile = UsersFileBackup.USERS_FILE;
    private UsersFileBackup backup = new UsersFileBackup();

    @BeforeEach
    void setUp() throws Exception {
        backup.backup();
    }

    @AfterEach
    void tearDown() throws Exception {
        backup.restore();
    }

    @Test
    void testLoadUsersTidakNull() throws Exception {
        ArrayList<User> users = DataStorage.loadUsers();

        assertNotNull(users);
    }

    @Test
    void testSaveDanLoadUsers() throws Exception {
        ArrayList<User> daftar = new ArrayList<>();
        User u = new User("testuser", "test@gmail.com", "12345");
        u.setTreatmentType("CAPD");
        daftar.add(u);

        DataStorage.saveUsers(daftar);
        ArrayList<User> hasil = DataStorage.loadUsers();

        assertEquals(1, hasil.size());
        assertEquals(u.getId(), hasil.get(0).getId());
        assertEquals("test@gmail.com", hasil.get(0).getEmail());
        assertEquals("CAPD", hasil.get(0).getTreatmentType());
    }

    @Test
    void testHasilLabIkutTersimpan() throws Exception {
        User u = new User("testuser", "test@gmail.com", "12345");
        u.setTreatmentType("Hemodialisis");
        LocalDate tgl = LocalDate.of(2026, 3, 1);
        u.getUserData().getLabResults().add(
                new LabResult("Lab Maret", tgl, 40.0, 1.2, 3.5, 9.0, 11.0, 30.0, "lab.pdf"));

        ArrayList<User> daftar = new ArrayList<>();
        daftar.add(u);
        DataStorage.saveUsers(daftar);

        LabResult lab = DataStorage.loadUsers().get(0).getUserData().getLabResults().get(0);
        assertEquals("Lab Maret", lab.getJudul());
        assertEquals(tgl, lab.getTanggal());
        assertEquals(40.0, lab.getUreum(), 0.001);
        assertEquals(1.2, lab.getKreatinin(), 0.001);
        assertEquals(3.5, lab.getAlbumin(), 0.001);
        assertEquals(9.0, lab.getKalsium(), 0.001);
        assertEquals(11.0, lab.getHemoglobin(), 0.001);
        assertEquals(30.0, lab.getVitD(), 0.001);
        assertEquals("lab.pdf", lab.getPdfPath());
    }

    @Test
    void testFileBelumAda() throws Exception {
        Files.deleteIfExists(usersFile);

        ArrayList<User> hasil = DataStorage.loadUsers();

        assertTrue(hasil.isEmpty());
        // file otomatis dibuat
        assertTrue(Files.exists(usersFile));
    }

    @Test
    void testFileKosong() throws Exception {
        Files.write(usersFile, new byte[0]);

        ArrayList<User> hasil = DataStorage.loadUsers();

        assertTrue(hasil.isEmpty());
        // file kosong ditulis ulang jadi xml yang valid
        assertTrue(Files.size(usersFile) > 0);
    }

    @Test
    void testXmlTanpaUser() throws Exception {
        Files.writeString(usersFile, "<?xml version=\"1.0\" encoding=\"UTF-8\"?><users></users>");

        ArrayList<User> hasil = DataStorage.loadUsers();

        assertNotNull(hasil);
        assertTrue(hasil.isEmpty());
    }

    @Test
    void testXmlRusak() throws Exception {
        Files.writeString(usersFile, "bukan xml");

        ArrayList<User> hasil = DataStorage.loadUsers();

        assertNotNull(hasil);
        assertTrue(hasil.isEmpty());
    }

    @Test
    void testFolderDatabaseBelumAda() throws Exception {
        Files.deleteIfExists(usersFile);
        Files.delete(usersFile.getParent());

        DataStorage.saveUsers(new ArrayList<>());

        assertTrue(Files.exists(usersFile));
    }

    @Test
    void testXmlDisimpanRapi() throws Exception {
        ArrayList<User> daftar = new ArrayList<>();
        daftar.add(new User("testuser", "test@gmail.com", "12345"));

        DataStorage.saveUsers(daftar);

        assertTrue(Files.readString(usersFile).contains("\n    <user>"));
    }
}
