package com.example.praventa.utils;

import com.example.praventa.model.articles.Article;
import com.example.praventa.model.articles.ArticleListWrapper;
import com.example.praventa.model.users.BodyMetrics;
import com.example.praventa.model.users.LifestyleData;
import com.example.praventa.model.users.PersonalData;
import com.example.praventa.model.users.User;
import com.example.praventa.model.users.UserListWrapper;
import jakarta.xml.bind.UnmarshalException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class XmlUtilsTest {

    @TempDir
    Path tempDir;

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void shouldReturnEmptyUserWrapperForMissingOrEmptyFile(boolean createEmptyFile) throws Exception {
        // Arrange
        Path file = tempDir.resolve("users.xml");
        if (createEmptyFile) {
            Files.createFile(file);
        }

        // Act
        UserListWrapper wrapper = XmlUtils.loadUsers(file.toFile());

        // Assert
        assertNotNull(wrapper);
        assertTrue(wrapper.getUsers().isEmpty());
    }

    @Test
    void shouldSaveAndLoadNestedUserData() throws Exception {
        // Arrange
        Path file = tempDir.resolve("users.xml");
        User user = new User(7, "nara", "nara@example.test", "user", "profile.png", "0812");
        user.setPassword("password");
        PersonalData personalData = new PersonalData();
        personalData.setGender("female");
        personalData.setAge("30");
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(60);
        metrics.setHeight(165);
        personalData.setBodyMetrics(metrics);
        user.setPersonalData(personalData);
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(List.of(user));

        // Act
        XmlUtils.saveUsers(wrapper, file.toFile());
        User loaded = XmlUtils.loadUsers(file.toFile()).getUserById(7);

        // Assert
        assertTrue(Files.readString(file).lines().count() > 2);
        assertNotNull(loaded);
        assertEquals("nara", loaded.getUsername());
        assertEquals("password", loaded.getPassword());
        assertEquals("female", loaded.getPersonalData().getGender());
        assertEquals("30", loaded.getPersonalData().getAge());
        assertEquals(60, loaded.getPersonalData().getBodyMetrics().getWeight());
        assertEquals(165, loaded.getPersonalData().getBodyMetrics().getHeight());
    }

    @Test
    void shouldAppendUserWhenSavingUserToMissingFile() throws Exception {
        // Arrange
        Path file = tempDir.resolve("new-users.xml");
        User newUser = new User(3, "new-user", "new@example.test", "user", null, null);

        // Act
        XmlUtils.saveUser(newUser, file.toFile());
        UserListWrapper loaded = XmlUtils.loadUsers(file.toFile());

        // Assert
        assertEquals(1, loaded.getUsers().size());
        assertEquals("new-user", loaded.getUsers().get(0).getUsername());
    }

    @Test
    void shouldReplaceUserDataWithoutOverwritingOtherFields() throws Exception {
        // Arrange
        Path file = tempDir.resolve("users.xml");
        User existing = new User(1, "nara", "nara@example.test", "user", null, null);
        existing.setPassword("keep-password");
        UserListWrapper initial = new UserListWrapper();
        initial.setUsers(new ArrayList<>(List.of(existing)));
        XmlUtils.saveUsers(initial, file.toFile());

        User update = new User();
        update.setUsername("nara");
        update.setRecommendation("updated recommendation");
        LifestyleData expectedLifestyle = new LifestyleData();
        expectedLifestyle.setFastFoodFrequency(2);
        update.setLifestyleData(expectedLifestyle);

        // Act
        XmlUtils.saveUser(update, file.toFile());
        User saved = XmlUtils.loadUsers(file.toFile()).getUsers().get(0);

        // Assert
        assertEquals("updated recommendation", saved.getRecommendation());
        assertEquals("keep-password", saved.getPassword());
        assertEquals(2, saved.getLifestyleData().getFastFoodFrequency());
    }

    @Test
    void shouldThrowWhenLoadingMalformedUserXml() throws Exception {
        // Arrange
        Path file = tempDir.resolve("malformed-users.xml");
        Files.writeString(file, "<users><user>");

        // Act & Assert
        assertThrows(UnmarshalException.class, () -> XmlUtils.loadUsers(file.toFile()));
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void shouldReturnEmptyArticleWrapperForMissingOrEmptyFile(boolean createEmptyFile) throws Exception {
        // Arrange
        Path file = tempDir.resolve("articles.xml");
        if (createEmptyFile) {
            Files.createFile(file);
        }

        // Act
        ArticleListWrapper wrapper = XmlUtils.loadArtikels(file.toFile());

        // Assert
        assertNotNull(wrapper);
        assertNull(wrapper.getArticleList());
    }

    @Test
    void shouldReplaceOnlyMatchingArticleByCaseInsensitiveTitleAndDate() throws Exception {
        // Arrange
        Path file = tempDir.resolve("articles.xml");
        List<Article> initialArticles = List.of(
                new Article("2026-03-15", "Target", "old version", "old.png"),
                new Article("2026-03-16", "Target", "different date", "date.png"),
                new Article("2026-03-15", "Other", "different title", "other.png")
        );
        ArticleListWrapper initial = new ArticleListWrapper();
        initial.setArticleList(initialArticles);
        XmlUtils.saveArtikels(initial, file.toFile());
        Article replacement = new Article("2026-03-15", "target", "new version", "new.png");

        // Act
        XmlUtils.saveArtikel(replacement, file.toFile());
        List<Article> saved = XmlUtils.loadArtikels(file.toFile()).getArticleList();

        // Assert
        assertTrue(Files.readString(file).lines().count() > 2);
        assertEquals(3, saved.size());
        assertEquals("different date", saved.get(0).getDeskripsi());
        assertEquals("different title", saved.get(1).getDeskripsi());
        assertEquals("new version", saved.get(2).getDeskripsi());
    }

    @Tag("suspected-bug")
    @Test
    void shouldSaveFirstArticleWhenArticleFileDoesNotExist() throws Exception {
        // Arrange
        Path file = tempDir.resolve("first-article.xml");
        Article newArticle = new Article("2026-03-15", "First", "Content", "cover.png");

        // Act
        XmlUtils.saveArtikel(newArticle, file.toFile());
        Article saved = XmlUtils.loadArtikels(file.toFile()).getArticleList().get(0);

        // Assert
        assertEquals("First", saved.getJudul());
        assertEquals("Content", saved.getDeskripsi());
    }
}
