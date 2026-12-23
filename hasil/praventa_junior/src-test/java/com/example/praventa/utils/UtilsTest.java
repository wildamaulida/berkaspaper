package com.example.praventa.utils;

import com.example.praventa.controller.BaseSidebarController;
import com.example.praventa.model.articles.Article;
import com.example.praventa.model.articles.ArticleListWrapper;
import com.example.praventa.model.users.User;
import com.example.praventa.model.users.UserListWrapper;

import jakarta.xml.bind.annotation.XmlSchema;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class UtilsTest {
    @TempDir
    Path tmp;

    @Test
    void session() {
        assertThat(Session.isLoggedIn()).isFalse();

        assertThat(Session.getCurrentUserId()).isNull();

        User u = new User(5, "budi", null, null, null, null);

        Session.setCurrentUser(u);
        assertThat(Session.isLoggedIn()).isTrue();

        assertThat(Session.getCurrentUser()).isSameAs(u);

        assertThat(Session.getCurrentUserId()).isEqualTo("5");
        Session.clear();
        assertThat(Session.getCurrentUser()).isNull();

        assertThat(Session.getDefaultPage()).isEqualTo("beranda_user.fxml");

        Session.setDefaultPage("admin.fxml");

        assertThat(Session.getDefaultPage()).isEqualTo("admin.fxml");

        assertThat(Session.isUpdatedPersonalDisease()).isFalse();

        Session.setUpdatedPersonalDisease(true);

        assertThat(Session.isUpdatedPersonalDisease()).isTrue();

        BaseSidebarController fake = new BaseSidebarController () {
            public void loadPage (String fxml) {

            }
        };

        Session.setSidebarController(fake);

        assertThat(Session.getSidebarController()).isSameAs(fake);
    }

    @Test
    void xmlUsers() throws Exception {
        File f = tmp.resolve("Users.xml").toFile();

        assertThat(XmlUtils.loadUsers(f).getUsers()).isEmpty();

        Files.createFile(f.toPath());

        assertThat(XmlUtils.loadUsers(f).getUsers()).isEmpty();

        XmlUtils.saveUser(new User(1, "budi", "b@gmail.com", "user", null, null), f);

        User upd = new User(1, "budi", null, null, null, null);

        upd.setRecommendation("rek");

        XmlUtils.saveUser(upd, f);   

        assertThat(Files.readString(f.toPath())).containsPattern("\\s<user>");

        List<User> users = XmlUtils.loadUsers(f).getUsers();

        assertThat(users).hasSize(1);
        assertThat(users.get(0).getEmail()).isEqualTo("b@gmail.com");

        assertThat(users.get(0).getRecommendation()).isEqualTo("rek");
    }

    @Test
    void xmlArticles() throws Exception {
        File f = tmp.resolve("articles.xml").toFile();

        assertThat(XmlUtils.loadArtikels(f).getArticleList()).isNull();

        Files.createFile(f.toPath());

        assertThat(XmlUtils.loadArtikels(f).getArticleList()).isNull();

        ArticleListWrapper w = new ArticleListWrapper();

        w.setArticleList(new ArrayList<>(List.of(new Article("01", "Diabetes", "lama", "a"), new Article("02", "Diabetes", "beda tanggal", "b"))));

        XmlUtils.saveArtikels(w, f);

        XmlUtils.saveArtikel(new Article("01", "DIABETES", "baru", "c"), f);

        assertThat(Files.readString(f.toPath())).containsPattern("\\s<article>");
        assertThat(XmlUtils.loadArtikels(f).getArticleList()).extracting(Article::getDeskripsi).containsExactly("beda tanggal", "baru");
    }
}