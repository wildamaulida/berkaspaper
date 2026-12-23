package com.example.praventa.utils;

import com.example.praventa.model.articles.Article;
import com.example.praventa.model.articles.ArticleListWrapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class XmlUtilsSpikeTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldRoundTripArticleListThroughXml() throws Exception {
        // Arrange
        Path file = tempDir.resolve("articles.xml");
        Article expected = new Article("2026-01-02", "Judul", "Isi", "img.png");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(List.of(expected));

        // Act
        XmlUtils.saveArtikels(wrapper, file.toFile());
        Article actual = XmlUtils.loadArtikels(file.toFile()).getArticleList().get(0);

        // Assert
        assertEquals(expected.getTanggal(), actual.getTanggal());
        assertEquals(expected.getJudul(), actual.getJudul());
        assertEquals(expected.getDeskripsi(), actual.getDeskripsi());
        assertEquals(expected.getImagePath(), actual.getImagePath());
    }
}
