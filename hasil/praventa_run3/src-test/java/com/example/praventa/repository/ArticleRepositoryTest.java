package com.example.praventa.repository;

import com.example.praventa.model.articles.Article;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceAccessMode;
import org.junit.jupiter.api.parallel.ResourceLock;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.AbstractList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ResourceLock(value = "project-article-data", mode = ResourceAccessMode.READ_WRITE)
class ArticleRepositoryTest {

    private final Path dataFile = Path.of("data", "articles.xml");
    private byte[] originalFile;

    @BeforeEach
    void preserveProjectData() throws IOException {
        originalFile = Files.readAllBytes(dataFile);
    }

    @AfterEach
    void restoreProjectData() throws IOException {
        Files.write(dataFile, originalFile);
    }

    @Test
    void shouldLoadArticlesFromProjectXml() {
        List<Article> articles = new ArticleRepository().loadArticles();

        assertThat(articles).isNotEmpty();
        assertThat(articles).allSatisfy(article -> {
            assertThat(article.getJudul()).isNotBlank();
            assertThat(article.getTanggal()).isNotBlank();
        });
    }

    @Test
    void shouldPersistAndReloadTheProvidedArticles() throws IOException {
        Article expected = new Article("2030-01-02", "Test article", "Isi uji", "test.png");
        ArticleRepository repository = new ArticleRepository();

        repository.saveArticles(List.of(expected));
        List<Article> reloaded = repository.loadArticles();

        assertThat(Files.readString(dataFile)).contains("\n    <article>");
        assertThat(reloaded)
                .extracting(Article::getTanggal, Article::getJudul, Article::getDeskripsi, Article::getImagePath)
                .containsExactly(org.assertj.core.groups.Tuple.tuple(
                        "2030-01-02", "Test article", "Isi uji", "test.png"));
    }

    @Test
    void shouldReturnEmptyListWhenTheProjectXmlIsMalformed() throws IOException {
        Files.write(dataFile, "<articles><article>".getBytes(StandardCharsets.UTF_8));

        List<Article> recovered = new ArticleRepository().loadArticles();

        assertThat(recovered).isEmpty();
        recovered.add(new Article("2030-01-03", "Recovered", "Isi", "recovered.png"));
        assertThat(recovered).extracting(Article::getJudul).containsExactly("Recovered");
    }

    @Test
    void shouldHandleSerializationFailureWithoutThrowing() {
        List<Article> unreadableArticles = new AbstractList<>() {
            @Override
            public Article get(int index) {
                throw new IllegalStateException("Unable to read test article");
            }

            @Override
            public int size() {
                return 1;
            }
        };

        Assertions.assertDoesNotThrow(() -> new ArticleRepository().saveArticles(unreadableArticles));
    }
}
