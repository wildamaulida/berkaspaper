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
import jakarta.xml.bind.JAXBException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class XmlUtilsTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void shouldReturnEmptyUserWrapperForMissingOrEmptyFile() throws Exception {
        // Arrange
        File missingFile = temporaryDirectory.resolve("missing-users.xml").toFile();
        File emptyFile = temporaryDirectory.resolve("empty-users.xml").toFile();
        assertThat(emptyFile.createNewFile()).isTrue();

        // Act
        UserListWrapper missingResult = XmlUtils.loadUsers(missingFile);
        UserListWrapper emptyResult = XmlUtils.loadUsers(emptyFile);

        // Assert
        assertThat(missingResult.getUsers()).isEmpty();
        assertThat(emptyResult.getUsers()).isEmpty();
    }

    @Test
    void shouldSaveAndLoadNestedUserHealthData() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("users.xml").toFile();
        User user = new User(8, "nested", "nested@example.test", "user", "avatar.png", "0812");
        user.setPassword("secret");
        PersonalData personalData = new PersonalData();
        personalData.setGender("Perempuan");
        personalData.setAge("35");
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(63);
        metrics.setHeight(168);
        personalData.setBodyMetrics(metrics);
        user.setPersonalData(personalData);

        LifestyleData lifestyle = new LifestyleData();
        lifestyle.setDrinkType("Air putih");
        lifestyle.setSleepHabits(List.of("Tidur awal"));
        user.setLifestyleData(lifestyle);

        FamilyDiseaseHistory familyHistory = new FamilyDiseaseHistory();
        familyHistory.setRelation("Ibu");
        familyHistory.setDiseaseName("Hipertensi");
        familyHistory.setDiagnosedAge(52);
        familyHistory.setStatus("Aktif");
        user.setFamilyDiseaseHistoryList(List.of(familyHistory));

        PersonalDisease disease = new PersonalDisease();
        disease.setName("Asma");
        disease.setDiagnosedYear(2018);
        disease.setHospitalized(true);
        disease.setUnderTreatment(true);
        disease.setTreatmentDetails("Inhaler");
        user.setPersonalDiseases(List.of(disease));

        user.setQuestionnaireResults(List.of(new QuestionnaireResult(
                "Kebiasaan", List.of(new QuestionAnswer("Berolahraga?", true)))));
        user.setRiskAnalysis(new RiskAnalysis(
                List.of(new RiskData("Diabetes", 20.0, "#ff0000")), List.of(20, 40)));
        user.setRecommendation("Rekomendasi Tidur\n- Tidur cukup");
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(List.of(user));

        // Act
        XmlUtils.saveUsers(wrapper, xmlFile);
        User loaded = XmlUtils.loadUsers(xmlFile).getUsers().get(0);
        String savedXml = Files.readString(xmlFile.toPath());

        // Assert
        assertThat(savedXml).containsPattern("<users>\\s+<user>");
        assertThat(loaded.getUsername()).isEqualTo("nested");
        assertThat(loaded.getPassword()).isEqualTo("secret");
        assertThat(loaded.getPersonalData().getBodyMetrics().getWeight()).isEqualTo(63);
        assertThat(loaded.getPersonalData().getBodyMetrics().getHeight()).isEqualTo(168);
        assertThat(loaded.getLifestyleData().getSleepHabits()).containsExactly("Tidur awal");
        assertThat(loaded.getFamilyDiseaseHistoryList()).hasSize(1);
        assertThat(loaded.getFamilyDiseaseHistoryList().get(0).getDiseaseName()).isEqualTo("Hipertensi");
        assertThat(loaded.getPersonalDiseases().get(0).getTreatmentDetails()).isEqualTo("Inhaler");
        assertThat(loaded.getQuestionnaireResults().get(0).getQuestionAnswers().get(0).isAnswer()).isTrue();
        assertThat(loaded.getRiskAnalysis().getRisks().get(0).getPercentage()).isEqualTo(20.0);
        assertThat(loaded.getRecommendation()).isEqualTo("Rekomendasi Tidur\n- Tidur cukup");
    }

    @Test
    void shouldThrowJaxbExceptionWhenUserXmlCannotBeParsed() throws IOException {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("invalid-users.xml").toFile();
        Files.writeString(xmlFile.toPath(), "<users><user>");

        // Act & Assert
        assertThatThrownBy(() -> XmlUtils.loadUsers(xmlFile))
                .isInstanceOf(JAXBException.class);
    }

    @Test
    void shouldAddUserWhenSavingToMissingUserFile() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("new-users.xml").toFile();
        User newUser = new User(2, "new", "new@example.test", "user", null, null);

        // Act
        XmlUtils.saveUser(newUser, xmlFile);
        List<User> loadedUsers = XmlUtils.loadUsers(xmlFile).getUsers();

        // Assert
        assertThat(loadedUsers).hasSize(1);
        assertThat(loadedUsers.get(0).getUsername()).isEqualTo("new");
    }

    @Test
    void shouldUpdateSupportedUserDataWithoutReplacingProfile() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("updated-users.xml").toFile();
        User existing = new User(1, "same", "same@example.test", "user", null, null);
        UserListWrapper initial = new UserListWrapper();
        initial.setUsers(new ArrayList<>(List.of(existing)));
        XmlUtils.saveUsers(initial, xmlFile);

        LifestyleData lifestyle = new LifestyleData();
        lifestyle.setDrinkType("Air putih");
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        history.setRelation("Ayah");
        history.setDiseaseName("Diabetes");
        User update = new User(99, "same", "replacement@example.test", "admin", null, null);
        update.setLifestyleData(lifestyle);
        update.setRecommendation("Rekomendasi Makan\n- Buah");
        update.setFamilyDiseaseHistoryList(List.of(history));

        // Act
        XmlUtils.saveUser(update, xmlFile);
        User loaded = XmlUtils.loadUsers(xmlFile).getUsers().get(0);

        // Assert
        assertThat(loaded.getId()).isEqualTo(1);
        assertThat(loaded.getEmail()).isEqualTo("same@example.test");
        assertThat(loaded.getRole()).isEqualTo("user");
        assertThat(loaded.getLifestyleData().getDrinkType()).isEqualTo("Air putih");
        assertThat(loaded.getRecommendation()).isEqualTo("Rekomendasi Makan\n- Buah");
        assertThat(loaded.getFamilyDiseaseHistoryList()).hasSize(1);
        assertThat(loaded.getFamilyDiseaseHistoryList().get(0).getDiseaseName()).isEqualTo("Diabetes");
    }

    @Test
    void shouldLeaveUserCollectionUnchangedWhenSavingNullUser() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("null-user.xml").toFile();
        User existing = new User(1, "existing", "existing@example.test", "user", null, null);
        UserListWrapper wrapper = new UserListWrapper();
        wrapper.setUsers(List.of(existing));
        XmlUtils.saveUsers(wrapper, xmlFile);

        // Act
        XmlUtils.saveUser(null, xmlFile);

        // Assert
        assertThat(XmlUtils.loadUsers(xmlFile).getUsers()).extracting(User::getUsername)
                .containsExactly("existing");
    }

    @Test
    void shouldReturnEmptyArticleWrapperForMissingOrEmptyFile() throws Exception {
        // Arrange
        File missingFile = temporaryDirectory.resolve("missing-articles.xml").toFile();
        File emptyFile = temporaryDirectory.resolve("empty-articles.xml").toFile();
        assertThat(emptyFile.createNewFile()).isTrue();

        // Act
        ArticleListWrapper missingResult = XmlUtils.loadArtikels(missingFile);
        ArticleListWrapper emptyResult = XmlUtils.loadArtikels(emptyFile);

        // Assert
        assertThat(missingResult).isNotNull();
        assertThat(missingResult.getArticleList()).isNull();
        assertThat(emptyResult.getArticleList()).isNull();
    }

    @Test
    void shouldSaveAndLoadArticlesThroughXmlUtility() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("articles.xml").toFile();
        Article first = new Article("2026-03-14", "Pertama", "Isi pertama", "1.png");
        Article second = new Article("2026-03-15", "Kedua", "Isi kedua", "2.png");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(List.of(first, second));

        // Act
        XmlUtils.saveArtikels(wrapper, xmlFile);
        List<Article> loaded = XmlUtils.loadArtikels(xmlFile).getArticleList();
        String savedXml = Files.readString(xmlFile.toPath());

        // Assert
        assertThat(savedXml).containsPattern("<articles>\\s+<article>");
        assertThat(loaded).extracting(Article::getJudul).containsExactly("Pertama", "Kedua");
        assertThat(loaded.get(1).getImagePath()).isEqualTo("2.png");
    }

    @Test
    void shouldThrowJaxbExceptionWhenArticleXmlCannotBeParsed() throws IOException {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("invalid-articles.xml").toFile();
        Files.writeString(xmlFile.toPath(), "<articles><article>");

        // Act & Assert
        assertThatThrownBy(() -> XmlUtils.loadArtikels(xmlFile))
                .isInstanceOf(JAXBException.class);
    }

    @Test
    void shouldReplaceArticleMatchingTitleAndDateIgnoringCase() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("replace-article.xml").toFile();
        Article existing = new Article("2026-03-14", "Judul", "lama", "lama.png");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(new ArrayList<>(List.of(existing)));
        XmlUtils.saveArtikels(wrapper, xmlFile);
        Article replacement = new Article("2026-03-14", "JUDUL", "baru", "baru.png");

        // Act
        XmlUtils.saveArtikel(replacement, xmlFile);
        List<Article> loaded = XmlUtils.loadArtikels(xmlFile).getArticleList();

        // Assert
        assertThat(loaded).hasSize(1);
        assertThat(loaded.get(0).getDeskripsi()).isEqualTo("baru");
        assertThat(loaded.get(0).getImagePath()).isEqualTo("baru.png");
    }

    @Test
    void shouldKeepUnmatchedArticlesWhenAddingNewArticle() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("add-article.xml").toFile();
        Article existing = new Article("2026-03-14", "Lama", "Isi lama", "lama.png");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(new ArrayList<>(List.of(existing)));
        XmlUtils.saveArtikels(wrapper, xmlFile);

        // Act
        XmlUtils.saveArtikel(new Article("2026-03-15", "Baru", "Isi baru", "baru.png"), xmlFile);
        List<Article> loaded = XmlUtils.loadArtikels(xmlFile).getArticleList();

        // Assert
        assertThat(loaded).extracting(Article::getJudul).containsExactly("Lama", "Baru");
    }

    @Test
    void shouldKeepArticleWhenTitleMatchesButDateDiffers() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("different-date.xml").toFile();
        Article existing = new Article("2026-03-14", "Judul", "Isi lama", "lama.png");
        ArticleListWrapper wrapper = new ArticleListWrapper();
        wrapper.setArticleList(new ArrayList<>(List.of(existing)));
        XmlUtils.saveArtikels(wrapper, xmlFile);

        // Act
        XmlUtils.saveArtikel(new Article("2026-03-15", "JUDUL", "Isi baru", "baru.png"), xmlFile);
        List<Article> loaded = XmlUtils.loadArtikels(xmlFile).getArticleList();

        // Assert
        assertThat(loaded).hasSize(2);
        assertThat(loaded).extracting(Article::getTanggal).containsExactly("2026-03-14", "2026-03-15");
    }

    @Test
    @Tag("suspected-bug")
    void shouldSaveFirstArticleWhenArticleFileDoesNotExist() throws Exception {
        // Arrange
        File xmlFile = temporaryDirectory.resolve("first-article.xml").toFile();
        Article first = new Article("2026-03-14", "Pertama", "Isi", "foto.png");

        // Act
        XmlUtils.saveArtikel(first, xmlFile);

        // Assert
        assertThat(XmlUtils.loadArtikels(xmlFile).getArticleList()).containsExactly(first);
    }
}
