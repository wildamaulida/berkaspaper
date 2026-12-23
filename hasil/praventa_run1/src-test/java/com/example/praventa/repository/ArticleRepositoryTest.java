package com.example.praventa.repository;

import com.example.praventa.model.articles.Article;
import com.example.praventa.support.ConsoleCapture;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

class ArticleRepositoryTest {

    private final Path articleFile = Paths.get("data", "articles.xml");
    private byte[] originalContents;
    private boolean fileOriginallyExisted;

    @BeforeEach
    void preserveProjectData() throws IOException {
        fileOriginallyExisted = Files.exists(articleFile);
        if (fileOriginallyExisted) {
            originalContents = Files.readAllBytes(articleFile);
        }
    }

    @AfterEach
    void restoreProjectData() throws IOException {
        if (Files.isDirectory(articleFile)) {
            Files.delete(articleFile);
        }
        if (fileOriginallyExisted) {
            Files.write(articleFile, originalContents);
        } else {
            Files.deleteIfExists(articleFile);
        }
    }

    @Test
    void shouldSaveAndLoadArticleValuesInXml() throws IOException {
        // Arrange
        ArticleRepository repository = new ArticleRepository();
        Article article = new Article("2026-03-14", "Artikel uji", "Deskripsi uji", "uji.png");

        // Act
        repository.saveArticles(List.of(article));
        List<Article> loadedArticles = repository.loadArticles();

        // Assert
        assertThat(loadedArticles).hasSize(1);
        assertThat(loadedArticles.get(0).getTanggal()).isEqualTo("2026-03-14");
        assertThat(loadedArticles.get(0).getJudul()).isEqualTo("Artikel uji");
        assertThat(loadedArticles.get(0).getDeskripsi()).isEqualTo("Deskripsi uji");
        assertThat(loadedArticles.get(0).getImagePath()).isEqualTo("uji.png");
        assertThat(Files.readString(articleFile)).containsPattern("<articles>\\s+<article>");
    }

    @Test
    void shouldReturnEmptyListWhenArticleFileIsMissing() throws IOException {
        // Arrange
        Files.deleteIfExists(articleFile);
        ArticleRepository repository = new ArticleRepository();

        // Act
        List<Article> articles;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            articles = repository.loadArticles();
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(articles).isEmpty();
        assertThat(errorOutput).contains("Exception");
    }

    @Test
    void shouldReturnEmptyListWhenArticleXmlIsMalformed() throws IOException {
        // Arrange
        Files.writeString(articleFile, "<articles><article>");
        ArticleRepository repository = new ArticleRepository();

        // Act
        List<Article> articles;
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            articles = repository.loadArticles();
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(articles).isEmpty();
        assertThat(errorOutput).contains("Exception");
    }

    @Test
    void shouldReturnMutableFallbackListWhenArticleXmlIsMalformed() throws IOException {
        // Arrange
        Files.writeString(articleFile, "<articles><article>");
        ArticleRepository repository = new ArticleRepository();
        Article recovered = new Article("2026-03-14", "Recovered", "Recovered item", "recovered.png");

        // Act
        List<Article> articles;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            articles = repository.loadArticles();
        }
        articles.add(recovered);

        // Assert
        assertThat(articles).containsExactly(recovered);
    }

    @Test
    void shouldSwallowWriteFailureWhenTargetIsDirectory() throws IOException {
        // Arrange
        Files.deleteIfExists(articleFile);
        Files.createDirectory(articleFile);
        ArticleRepository repository = new ArticleRepository();

        // Act
        String errorOutput;
        try (ConsoleCapture capture = new ConsoleCapture()) {
            assertThatCode(() -> repository.saveArticles(List.of(
                    new Article("2026-03-14", "Artikel", "Deskripsi", "gambar.png"))))
                    .doesNotThrowAnyException();
            errorOutput = capture.standardError();
        }

        // Assert
        assertThat(Files.isDirectory(articleFile)).isTrue();
        assertThat(errorOutput).contains("Exception");
    }
}
