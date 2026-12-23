package com.example.praventa.repository;

import com.example.praventa.model.articles.Article;
import com.example.praventa.model.users.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;
import static org.assertj.core.api.Assertions.assertThat;

/** Repository memakai path tetap data/*.xml: backup sebelum test, kembalikan sesudahnya. */
class RepositoryTest {

    static final Path USERS = Path.of("data/users.xml"), ARTICLES = Path.of("data/articles.xml");
    static final Path BK_USERS = Path.of("target/users.bak"), BK_ARTICLES = Path.of("target/articles.bak");

    @BeforeEach
    void seed() throws Exception {
        Files.copy(USERS, BK_USERS, REPLACE_EXISTING);
        Files.copy(ARTICLES, BK_ARTICLES, REPLACE_EXISTING);
        Files.writeString(USERS, """
                <users>
                  <user><id>1</id><username>budi</username><password>rahasia</password><email>budi@mail.com</email><role>user</role></user>
                  <user><id>5</id><username>ani</username><password>ani123</password><email>ani@mail.com</email><role>pakar</role></user>
                </users>""");
    }

    @AfterEach
    void restore() throws Exception {
        for (Path p : List.of(USERS, ARTICLES)) if (Files.isDirectory(p)) Files.delete(p);
        Files.copy(BK_USERS, USERS, REPLACE_EXISTING);
        Files.copy(BK_ARTICLES, ARTICLES, REPLACE_EXISTING);
    }

    static User user(String username, String email) {
        User u = new User();
        u.setUsername(username);
        u.setEmail(email);
        return u;
    }

    @Test
    void loginAndLoad() {
        assertThat(UserRepository.loadUsers()).extracting(User::getUsername).containsExactly("budi", "ani");
        assertThat(UserRepository.findByUsernameAndPassword("budi", "rahasia").getId()).isEqualTo(1);
        assertThat(UserRepository.findByUsernameAndPassword("budi", "salah")).isNull();
        assertThat(UserRepository.findByUsernameAndPassword("x", "rahasia")).isNull();
    }

    @Test
    void register() {
        User baru = user("citra", "c@mail.com");
        assertThat(UserRepository.register(baru)).isTrue();
        assertThat(baru.getId()).isEqualTo(6);                          // id terbesar + 1
        assertThat(baru.getPersonalData().getGender()).isEqualTo("__");
        assertThat(baru.getPersonalData().getBodyMetrics().getWeight()).isZero();
        assertThat(UserRepository.register(user("BUDI", "lain@mail.com"))).isFalse();
        assertThat(UserRepository.register(user("lain", "ANI@mail.com"))).isFalse();
        assertThat(UserRepository.loadUsers()).hasSize(3);
    }

    @Test
    void missingFile() throws Exception {
        Files.delete(USERS);
        assertThat(UserRepository.loadUsers()).isEmpty();
        assertThat(UserRepository.findByUsernameAndPassword("budi", "rahasia")).isNull();
        User baru = user("p", "p@mail.com");
        assertThat(UserRepository.register(baru)).isTrue();
        assertThat(baru.getId()).isEqualTo(1);
    }

    @Test
    void corruptFile() throws Exception {
        Files.writeString(USERS, "bukan xml");
        assertThat(UserRepository.loadUsers()).isEmpty();
        assertThat(UserRepository.findByUsernameAndPassword("budi", "rahasia")).isNull();
        User u = user("budi", null);
        u.setId(1);
        assertThat(UserRepository.updateUser(u)).isFalse();
        UserRepository.saveToXml(u);
        assertThat(Files.readString(USERS)).isEqualTo("bukan xml");
    }

    @Test
    void saveUsers() throws Exception {
        assertThat(UserRepository.saveUsers(List.of(new User(9, "dodi", "d@mail.com", "user", null, null)))).isTrue();
        assertThat(Files.readString(USERS)).contains("\n    <user>");
        assertThat(UserRepository.loadUsers()).extracting(User::getUsername).containsExactly("dodi");
        Files.delete(USERS);
        Files.createDirectory(USERS);                                   // path jadi folder: gagal tulis
        assertThat(UserRepository.saveUsers(List.of(new User()))).isFalse();
    }

    @Test
    void updateUser() {
        User u = user("ani_baru", "ani.baru@mail.com");
        u.setId(5);
        u.setPhoneNumber("0811");
        u.setProfilePicture("baru.jpg");
        assertThat(UserRepository.updateUser(u)).isTrue();
        User s = UserRepository.findByUsernameAndPassword("ani_baru", "ani123");
        assertThat(List.of(s.getEmail(), s.getPhoneNumber(), s.getProfilePicture(), s.getRole()))
                .containsExactly("ani.baru@mail.com", "0811", "baru.jpg", "pakar");

        User x = user("x", null);
        x.setId(404);
        assertThat(UserRepository.updateUser(x)).isFalse();
    }

    @Test
    void saveToXml() {
        User u = user("budi", null);
        u.setRecommendation("Rekomendasi Makan:\n- Kurangi gula");
        UserRepository.saveToXml(u);
        UserRepository.saveToXml(null);
        assertThat(UserRepository.findByUsernameAndPassword("budi", "rahasia").getFoodRecommendations())
                .containsExactly("- Kurangi gula");
    }

    @Test
    void articles() throws Exception {
        ArticleRepository repo = new ArticleRepository();
        repo.saveArticles(List.of(new Article("01", "Judul", "Isi", "a")));
        assertThat(Files.readString(ARTICLES)).contains("\n    <article>");
        assertThat(repo.loadArticles()).extracting(Article::getJudul).containsExactly("Judul");
        Files.writeString(ARTICLES, "rusak");
        assertThat(repo.loadArticles()).isEmpty();
        Files.delete(ARTICLES);
        Files.createDirectory(ARTICLES);
        repo.saveArticles(List.of(new Article()));                      // error ditangkap di dalam
    }
}