package com.example.praventa.model.articles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ArticleTest {

    @Test
    void shouldDefaultAllArticleFieldsToNull() {
        // Arrange & Act
        Article article = new Article();

        // Assert
        assertAll(
                () -> assertNull(article.getTanggal()),
                () -> assertNull(article.getJudul()),
                () -> assertNull(article.getDeskripsi()),
                () -> assertNull(article.getImagePath())
        );
    }

    @Test
    void shouldInitializeFieldsFromConstructor() {
        // Arrange & Act
        Article article = new Article("2026-03-15", "Judul", "Deskripsi", "img.png");

        // Assert
        assertAll(
                () -> assertEquals("2026-03-15", article.getTanggal()),
                () -> assertEquals("Judul", article.getJudul()),
                () -> assertEquals("Deskripsi", article.getDeskripsi()),
                () -> assertEquals("img.png", article.getImagePath())
        );
    }

    @Test
    void shouldStoreUpdatedArticleFields() {
        // Arrange
        Article article = new Article();

        // Act
        article.setTanggal("2026-04-01");
        article.setJudul("Updated title");
        article.setDeskripsi("Updated description");
        article.setImagePath("updated.png");

        // Assert
        assertAll(
                () -> assertEquals("2026-04-01", article.getTanggal()),
                () -> assertEquals("Updated title", article.getJudul()),
                () -> assertEquals("Updated description", article.getDeskripsi()),
                () -> assertEquals("updated.png", article.getImagePath())
        );
    }
}
