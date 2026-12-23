package support;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class UsersFileFixture implements AutoCloseable {
    private final Path directory = Paths.get("src", "database");
    private final Path file = directory.resolve("users.xml");
    private final boolean directoryExisted = Files.exists(directory);
    private final boolean fileExisted = Files.exists(file);
    private final byte[] originalContents;

    public UsersFileFixture() throws IOException {
        originalContents = fileExisted ? Files.readAllBytes(file) : null;
    }

    public Path usersFile() {
        return file;
    }

    public void deleteUsersFile() throws IOException {
        Files.deleteIfExists(file);
    }

    public void writeRawXml(String xml) throws IOException {
        Files.createDirectories(directory);
        Files.write(file, xml.getBytes(java.nio.charset.StandardCharsets.UTF_8));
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
