package App;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Helper buat test yang nyentuh src/database/users.xml.
 * DataStorage pakai path yang di-hardcode, jadi file aslinya di-backup dulu
 * sebelum test lalu dikembalikan lagi setelah test selesai.
 *
 * Backup disimpan tetap di target/ (tidak dihapus tiap test), karena PIT kadang
 * mematikan JVM di tengah test. Kalau backup-nya file sementara, file asli bisa hilang.
 * Backup baru dibuat ulang setelah "mvn clean".
 */
public class UsersFileBackup {

    public static final Path USERS_FILE = Paths.get("src/database/users.xml");
    private static final Path BACKUP_FILE = Paths.get("target/users-xml-backup.xml");

    public void backup() throws IOException {
        // test sebelumnya mungkin terputus, kembalikan dulu file aslinya
        if (Files.exists(BACKUP_FILE)) {
            restore();
            return;
        }
        if (Files.exists(USERS_FILE)) {
            Files.createDirectories(BACKUP_FILE.getParent());
            Files.copy(USERS_FILE, BACKUP_FILE, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public void restore() throws IOException {
        if (Files.exists(BACKUP_FILE)) {
            Files.createDirectories(USERS_FILE.getParent());
            Files.copy(BACKUP_FILE, USERS_FILE, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    // kosongkan database biar test mulai dari kondisi bersih
    public void kosongkanDatabase() throws IOException {
        Files.deleteIfExists(USERS_FILE);
    }
}
