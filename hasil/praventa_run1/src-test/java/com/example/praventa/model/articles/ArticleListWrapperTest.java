package com.example.praventa.model.articles;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ArticleListWrapperTest {

    @Test
    void shouldRetainArticleOrderWhenListIsAssigned() {
        // Arrange
        Article first = new Article("2026-01-01", "Pertama", "Isi 1", "1.png");
        Article second = new Article("2026-01-02", "Kedua", "Isi 2", "2.png");
        List<Article> articles = List.of(first, second);
        ArticleListWrapper wrapper = new ArticleListWrapper();

        // Act
        wrapper.setArticleList(articles);

        // Assert
        assertThat(wrapper.getArticleList()).containsExactly(first, second);
    }

    @Test
    void shouldPreserveEmptyAndNullLists() {
        // Arrange
        ArticleListWrapper wrapper = new ArticleListWrapper();

        // Act
        wrapper.setArticleList(List.of());
        List<Article> emptyList = wrapper.getArticleList();
        wrapper.setArticleList(null);

        // Assert
        assertThat(emptyList).isEmpty();
        assertThat(wrapper.getArticleList()).isNull();
    }
}
