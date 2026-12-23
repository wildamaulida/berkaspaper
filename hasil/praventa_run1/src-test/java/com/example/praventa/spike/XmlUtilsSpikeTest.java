package com.example.praventa.spike;

import com.example.praventa.model.articles.Article;
import com.example.praventa.model.articles.ArticleListWrapper;
import com.example.praventa.utils.XmlUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class XmlUtilsSpikeTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void shouldPersistAndReloadArticlesThroughJaxb() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("articles.xml").toFile();
        Article expected = new Article("2026-01-02", "Judul", "Deskripsi", "gambar.png");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(List.of(expected));

        // Act
        XmlUtils.saveArtikels(wrapper, xmlFile);
        Article actual = XmlUtils.loadArtikels(xmlFile).getArticleList().get(0);

        // Assert
        assertThat(actual.getTanggal()).isEqualTo("2026-01-02");
        assertThat(actual.getJudul()).isEqualTo("Judul");
        assertThat(actual.getDeskripsi()).isEqualTo("Deskripsi");
        assertThat(actual.getImagePath()).isEqualTo("gambar.png");
    }
}
