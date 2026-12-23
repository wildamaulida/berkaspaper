package com.example.praventa.utils;

import com.example.praventa.model.articles.Article;
import com.example.praventa.model.articles.ArticleListWrapper;
import com.example.praventa.model.questionnaire.QuestionAnswer;
import com.example.praventa.model.questionnaire.QuestionnaireResult;
import com.example.praventa.model.questionnaire.RiskAnalysis;
import com.example.praventa.model.questionnaire.RiskData;
import com.example.praventa.model.users.BodyMetrics;
import com.example.praventa.model.users.FamilyDiseaseHistory;
import com.example.praventa.model.users.LifestyleData;
import com.example.praventa.model.users.PersonalData;
import com.example.praventa.model.users.PersonalDisease;
import com.example.praventa.model.users.User;
import com.example.praventa.model.users.UserListWrapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class XmlUtilsTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldReturnEmptyUserWrapperWhenFileDoesNotExist() throws Exception {
        var users = XmlUtils.loadUsers(tempDir.resolve("missing-users.xml").toFile());

        assertThat(users.getUsers()).isEmpty();
    }

    @Test
    void shouldReturnEmptyUserWrapperWhenFileIsEmpty() throws Exception {
        Path file = Files.createFile(tempDir.resolve("empty-users.xml"));

        assertThat(XmlUtils.loadUsers(file.toFile()).getUsers()).isEmpty();
    }

    @Test
    void shouldSaveAndLoadUsersWithNestedHealthData() throws Exception {
        Path file = tempDir.resolve("users.xml");
        User user = new User(3, "rani", "rani@example.test", "user", "profile.png", "0812");
        PersonalData personalData = new PersonalData();
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(60);
        metrics.setHeight(165);
        personalData.setGender("Perempuan");
        personalData.setAge("28");
        personalData.setBodyMetrics(metrics);
        LifestyleData lifestyle = new LifestyleData();
        lifestyle.setFastFoodFrequency(2);
        lifestyle.setSleepHabits(List.of("Tidur teratur"));
        PersonalDisease personalDisease = new PersonalDisease();
        personalDisease.setName("Asma");
        personalDisease.setDiagnosedYear(2018);
        FamilyDiseaseHistory familyDisease = new FamilyDiseaseHistory();
        familyDisease.setRelation("Ibu");
        familyDisease.setDiseaseName("Diabetes");
        familyDisease.setDiagnosedAge(52);
        familyDisease.setStatus("Aktif");
        QuestionnaireResult questionnaire = new QuestionnaireResult(
                "Kesehatan", List.of(new QuestionAnswer("Rutin olahraga?", true)));
        RiskAnalysis riskAnalysis = new RiskAnalysis(
                List.of(new RiskData("Diabetes", 12.5, "#abcdef")), List.of(12, 88));
        user.setPersonalData(personalData);
        user.setLifestyleData(lifestyle);
        user.setPersonalDiseases(List.of(personalDisease));
        user.setFamilyDiseaseHistoryList(List.of(familyDisease));
        user.setQuestionnaireResults(List.of(questionnaire));
        user.setRecommendation("Rekomendasi Makan\n- Buah");
        user.setRiskAnalysis(riskAnalysis);
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(List.of(user));

        XmlUtils.saveUsers(wrapper, file.toFile());
        User loaded = XmlUtils.loadUsers(file.toFile()).getUsers().get(0);

        assertThat(Files.readString(file)).contains("\n    <user>");
        assertThat(loaded.getUsername()).isEqualTo("rani");
        assertThat(loaded.getPersonalData().getBodyMetrics().getWeight()).isEqualTo(60);
        assertThat(loaded.getLifestyleData().getSleepHabits()).containsExactly("Tidur teratur");
        assertThat(loaded.getPersonalDiseases()).extracting(PersonalDisease::getName).containsExactly("Asma");
        assertThat(loaded.getFamilyDiseaseHistoryList())
                .extracting(FamilyDiseaseHistory::getDiseaseName).containsExactly("Diabetes");
        assertThat(loaded.getQuestionnaireResults().get(0).getQuestionAnswers().get(0).isAnswer()).isTrue();
        assertThat(loaded.getRiskAnalysis().getRisks().get(0).getPercentage()).isEqualTo(12.5);
    }

    @Test
    void shouldReturnEmptyArticleWrapperWhenFileDoesNotExist() throws Exception {
        ArticleListWrapper wrapper = XmlUtils.loadArtikels(tempDir.resolve("missing-articles.xml").toFile());

        assertThat(wrapper.getArticleList()).isNull();
    }

    @Test
    void shouldReturnEmptyArticleWrapperWhenFileIsEmpty() throws Exception {
        Path file = Files.createFile(tempDir.resolve("empty-articles.xml"));

        assertThat(XmlUtils.loadArtikels(file.toFile()).getArticleList()).isNull();
    }

    @Test
    void shouldUpdateMatchingUserWhenSavingOneUser() throws Exception {
        Path file = tempDir.resolve("users.xml");
        User existing = new User(1, "andi", "old@example.test", "user", null, null);
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(List.of(existing));
        XmlUtils.saveUsers(wrapper, file.toFile());
        User update = new User();
        update.setUsername("andi");
        update.setRecommendation("Rekomendasi Tidur\n- Cukup");

        XmlUtils.saveUser(update, file.toFile());

        assertThat(XmlUtils.loadUsers(file.toFile()).getUsers())
                .singleElement()
                .extracting(User::getRecommendation)
                .isEqualTo("Rekomendasi Tidur\n- Cukup");
    }

    @Test
    void shouldSaveAndLoadArticlesFromXmlFile() throws Exception {
        Path file = tempDir.resolve("articles.xml");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(List.of(new Article("2025-01-02", "Judul", "Deskripsi", "gambar.png")));

        XmlUtils.saveArtikels(wrapper, file.toFile());
        ArticleListWrapper loaded = XmlUtils.loadArtikels(file.toFile());

        assertThat(Files.readString(file)).contains("\n");
        assertThat(loaded.getArticleList())
                .extracting(Article::getJudul, Article::getTanggal, Article::getDeskripsi, Article::getImagePath)
                .containsExactly(org.assertj.core.groups.Tuple.tuple(
                        "Judul", "2025-01-02", "Deskripsi", "gambar.png"));
    }

    @Test
    void shouldReplaceArticleWithMatchingTitleAndDateIgnoringCase() throws Exception {
        Path file = tempDir.resolve("articles.xml");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(List.of(
                new Article("2025-01-02", "Judul", "lama", "lama.png"),
                new Article("2025-01-04", "Judul", "tanggal berbeda", "beda.png"),
                new Article("2025-01-03", "Lain", "tetap", "lain.png")));
        XmlUtils.saveArtikels(wrapper, file.toFile());

        XmlUtils.saveArtikel(new Article("2025-01-02", "JUDUL", "baru", "baru.png"), file.toFile());

        assertThat(XmlUtils.loadArtikels(file.toFile()).getArticleList())
                .extracting(Article::getJudul, Article::getDeskripsi)
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("Judul", "tanggal berbeda"),
                        org.assertj.core.groups.Tuple.tuple("Lain", "tetap"),
                        org.assertj.core.groups.Tuple.tuple("JUDUL", "baru"));
    }

    @Test
    @Tag("suspected-bug")
    void shouldCreateArticleListWhenSavingToMissingFile() throws Exception {
        Path file = tempDir.resolve("new-articles.xml");

        XmlUtils.saveArtikel(new Article("2025-01-02", "Judul", "Deskripsi", "gambar.png"), file.toFile());

        assertThat(XmlUtils.loadArtikels(file.toFile()).getArticleList())
                .extracting(Article::getJudul)
                .containsExactly("Judul");
    }
}
