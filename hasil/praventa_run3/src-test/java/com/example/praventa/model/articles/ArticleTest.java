package com.example.praventa.model.articles;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ArticleTest {

    @Test
    void shouldStoreValuesProvidedToConstructor() {
        Article article = new Article("2025-01-02", "Judul", "Deskripsi", "gambar.png");

        assertThat(article.getTanggal()).isEqualTo("2025-01-02");
        assertThat(article.getJudul()).isEqualTo("Judul");
        assertThat(article.getDeskripsi()).isEqualTo("Deskripsi");
        assertThat(article.getImagePath()).isEqualTo("gambar.png");
    }

    @Test
    void shouldExposeValuesSetThroughSetters() {
        Article article = new Article();
        article.setTanggal("2025-03-04");
        article.setJudul("Artikel");
        article.setDeskripsi("Isi");
        article.setImagePath("artikel.jpg");

        assertThat(article.getTanggal()).isEqualTo("2025-03-04");
        assertThat(article.getJudul()).isEqualTo("Artikel");
        assertThat(article.getDeskripsi()).isEqualTo("Isi");
        assertThat(article.getImagePath()).isEqualTo("artikel.jpg");
    }
}
