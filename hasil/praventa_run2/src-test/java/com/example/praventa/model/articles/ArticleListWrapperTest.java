package com.example.praventa.model.articles;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class ArticleListWrapperTest {

    @Test
    void shouldDefaultArticleListToNull() {
        // Arrange & Act
        ArticleListWrapper wrapper = new ArticleListWrapper();

        // Assert
        assertNull(wrapper.getArticleList());
    }

    @Test
    void shouldStoreArticleListIncludingEmptyLists() {
        // Arrange
        ArticleListWrapper wrapper = new ArticleListWrapper();
        List<Article> articles = List.of(new Article("2026-01-01", "Title", "Body", "image.png"));
        List<Article> emptyArticles = List.of();

        // Act
        wrapper.setArticleList(articles);

        // Assert
        assertSame(articles, wrapper.getArticleList());

        wrapper.setArticleList(emptyArticles);

        assertSame(emptyArticles, wrapper.getArticleList());
    }
}
