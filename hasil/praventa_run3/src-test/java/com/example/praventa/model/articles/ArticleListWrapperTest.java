package com.example.praventa.model.articles;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ArticleListWrapperTest {

    @Test
    void shouldExposeArticleListSetByCaller() {
        ArticleListWrapper wrapper = new ArticleListWrapper();
        List<Article> articles = new ArrayList<>(List.of(
                new Article("2025-01-01", "Pertama", "Isi 1", "1.png"),
                new Article("2025-01-02", "Kedua", "Isi 2", "2.png")));

        wrapper.setArticleList(articles);

        assertThat(wrapper.getArticleList()).isSameAs(articles);
        assertThat(wrapper.getArticleList())
                .extracting(Article::getJudul)
                .containsExactly("Pertama", "Kedua");
    }

    @Test
    void shouldPreserveNullListWhenAssigned() {
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(null);

        assertThat(wrapper.getArticleList()).isNull();
    }
}
