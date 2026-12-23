package com.example.praventa.model.articles;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ArticleTest {

    @Test
    void shouldInitializeAndExposeAllConstructorValues() {
        // Arrange & Act
        Article article = new Article("2026-03-14", "Judul", "Ringkasan", "foto.png");

        // Assert
        assertThat(article.getTanggal()).isEqualTo("2026-03-14");
        assertThat(article.getJudul()).isEqualTo("Judul");
        assertThat(article.getDeskripsi()).isEqualTo("Ringkasan");
        assertThat(article.getImagePath()).isEqualTo("foto.png");
    }

    @Test
    void shouldRoundTripAllFieldsThroughSetters() {
        // Arrange
        Article article = new Article();

        // Act
        article.setTanggal("2026-04-01");
        article.setJudul("Topik baru");
        article.setDeskripsi("Isi artikel");
        article.setImagePath("artikel.jpg");

        // Assert
        assertThat(article.getTanggal()).isEqualTo("2026-04-01");
        assertThat(article.getJudul()).isEqualTo("Topik baru");
        assertThat(article.getDeskripsi()).isEqualTo("Isi artikel");
        assertThat(article.getImagePath()).isEqualTo("artikel.jpg");
    }
}
