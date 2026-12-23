package com.example.praventa.repository;

import com.example.praventa.model.articles.Article;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArticleRepositoryTest {

    private final Path articlesFile = Path.of("data", "articles.xml").toAbsolutePath();
    private boolean originalFileExisted;
    private byte[] originalFileContents;

    @BeforeEach
    void preserveAndClearProjectArticlesFile() throws Exception {
        originalFileExisted = Files.exists(articlesFile);
        if (originalFileExisted) {
            originalFileContents = Files.readAllBytes(articlesFile);
        }
        Files.deleteIfExists(articlesFile);
    }

    @AfterEach
    void restoreProjectArticlesFile() throws Exception {
        if (Files.isDirectory(articlesFile)) {
            Files.delete(articlesFile);
        }
        if (originalFileExisted) {
            Files.write(articlesFile, originalFileContents);
        } else {
            Files.deleteIfExists(articlesFile);
        }
    }

    @Test
    void shouldSaveAndLoadArticlesFromConfiguredXmlFile() throws Exception {
        // Arrange
        Article expected = new Article("2026-03-15", "Judul", "Isi", "cover.png");
        ArticleRepository repository = new ArticleRepository();

        // Act
        repository.saveArticles(List.of(expected));
        List<Article> actual = repository.loadArticles();

        // Assert
        assertTrue(Files.exists(articlesFile));
        assertTrue(Files.readString(articlesFile).lines().count() > 2);
        assertEquals(1, actual.size());
        assertEquals(expected.getTanggal(), actual.get(0).getTanggal());
        assertEquals(expected.getJudul(), actual.get(0).getJudul());
        assertEquals(expected.getDeskripsi(), actual.get(0).getDeskripsi());
        assertEquals(expected.getImagePath(), actual.get(0).getImagePath());
    }

    @Test
    void shouldReturnEmptyListWhenArticleFileCannotBeRead() throws Exception {
        // Arrange
        ArticleRepository repository = new ArticleRepository();
        AtomicReference<List<Article>> articles = new AtomicReference<>();

        // Act
        String error = captureStandardError(() -> articles.set(repository.loadArticles()));

        // Assert
        assertTrue(articles.get().isEmpty());
        articles.get().add(new Article("2026-03-15", "Added", "Body", "image.png"));
        assertEquals(1, articles.get().size());
        assertFalse(error.isEmpty());
    }

    @Test
    void shouldHandleFailureWhenArticleXmlPathIsNotAFile() throws Exception {
        // Arrange
        Files.createDirectory(articlesFile);
        ArticleRepository repository = new ArticleRepository();

        // Act
        String error = captureStandardError(
                () -> repository.saveArticles(List.of(new Article("2026-03-15", "Judul", "Isi", "cover.png"))));

        // Assert
        assertTrue(Files.isDirectory(articlesFile));
        assertTrue(error.contains("JAXBException"));
    }

    private static String captureStandardError(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalError = System.err;
        try (PrintStream capturedError = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setErr(capturedError);
            action.run();
        } finally {
            System.setErr(originalError);
        }
        return output.toString(StandardCharsets.UTF_8);
    }
}
