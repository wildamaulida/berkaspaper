package com.example.praventa.model;

import com.example.praventa.model.articles.*;
import com.example.praventa.model.questionnaire.*;
import com.example.praventa.model.users.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ModelTest {

    static FamilyDiseaseHistory fam(String relation) {
        FamilyDiseaseHistory h = new FamilyDiseaseHistory();
        h.setRelation(relation);
        return h;
    }

    @Test
    void article() {
        Article a = new Article("t", "j", "d", "i");
        assertThat(List.of(a.getTanggal(), a.getJudul(), a.getDeskripsi(), a.getImagePath()))
                .containsExactly("t", "j", "d", "i");
        a = new Article();
        a.setTanggal("t2"); a.setJudul("j2"); a.setDeskripsi("d2"); a.setImagePath("i2");
        assertThat(List.of(a.getTanggal(), a.getJudul(), a.getDeskripsi(), a.getImagePath()))
                .containsExactly("t2", "j2", "d2", "i2");
        ArticleListWrapper w = new ArticleListWrapper();
        assertThat(w.getArticleList()).isNull();
        List<Article> list = List.of(a);
        w.setArticleList(list);
        assertThat(w.getArticleList()).isSameAs(list);
    }

    @Test
    void risk() {
        RiskData d = new RiskData("Hipertensi", 42.5, "red");
        assertThat(d.getName()).isEqualTo("Hipertensi");
        assertThat(d.getPercentage()).isEqualTo(42.5);
        assertThat(new RiskData().getName()).isNull();
        assertThat(new RiskData().getPercentage()).isZero();

        RiskAnalysis ra = new RiskAnalysis(List.of(d), List.of(1, 2));
        assertThat(ra.getRisks()).containsExactly(d);
        assertThat(ra.getChartValues()).containsExactly(1, 2);
        ra = new RiskAnalysis();
        assertThat(ra.getRisks()).isNull();
        ra.setRisks(List.of());
        ra.setChartValues(List.of(5));
        assertThat(ra.getRisks()).isEmpty();
        assertThat(ra.getChartValues()).containsExactly(5);
    }

    @Test
    void userDataModels() {
        BodyMetrics m = new BodyMetrics();
        assertThat(m.getWeight() + m.getHeight()).isZero();
        m.setWeight(70); m.setHeight(175);
        assertThat(List.of(m.getWeight(), m.getHeight())).containsExactly(70, 175);

        PersonalData pd = new PersonalData();
        assertThat(List.of(pd.getGender(), pd.getAge())).containsExactly("__", "__");
        assertThat(pd.getBodyMetrics()).isNotNull();
        pd.setGender("L"); pd.setAge("25"); pd.setBodyMetrics(m);
        assertThat(List.of(pd.getGender(), pd.getAge())).containsExactly("L", "25");
        assertThat(pd.getBodyMetrics()).isSameAs(m);

        PersonalDisease d = new PersonalDisease();
        assertThat(d.isHospitalized() || d.isUnderTreatment()).isFalse();
        d.setName("Diabetes"); d.setDiagnosedYear(2020); d.setActiveStatus("Aktif");
        d.setHospitalized(true); d.setUnderTreatment(true); d.setTreatmentDetails("Insulin");
        assertThat(List.of(d.getName(), d.getActiveStatus())).containsExactly("Diabetes", "Aktif");
        assertThat(d.getDiagnosedYear()).isEqualTo(2020);
        assertThat(d.isHospitalized() && d.isUnderTreatment()).isTrue();

        FamilyDiseaseHistory h = fam("Ayah");
        h.setDiseaseName("Hipertensi"); h.setDiagnosedAge(50); h.setStatus("Hidup");
        assertThat(List.of(h.getRelation(), h.getDiseaseName())).containsExactly("Ayah", "Hipertensi");
        assertThat(h.getDiagnosedAge()).isEqualTo(50);
        assertThat(h).hasToString(
                "FamilyDiseaseHistory{relation='Ayah', diseaseName='Hipertensi', diagnosedAge=50, status='Hidup'}");

        LifestyleData l = new LifestyleData();
        assertThat(l.getSleepHabits()).isEmpty();
        assertThatThrownBy(l::getFastFoodFrequency).isInstanceOf(NullPointerException.class);
        l.setFastFoodFrequency(3); l.setDrinkType("Teh"); l.setSmokingHabit("Tidak");
        l.setAlcoholHabit("Tidak"); l.setPhysicalActivity("Jarang"); l.setSleepHabits(List.of("Begadang"));
        l.setStressLevel(7); l.setMainStressCause("Kerja");
        assertThat(List.of(l.getFastFoodFrequency(), l.getStressLevel())).containsExactly(3, 7);
        assertThat(List.of(l.getDrinkType(), l.getSmokingHabit(), l.getAlcoholHabit(),
                l.getPhysicalActivity(), l.getMainStressCause()))
                .containsExactly("Teh", "Tidak", "Tidak", "Jarang", "Kerja");
        assertThat(l.getSleepHabits()).containsExactly("Begadang");
    }

    @Test
    void userFields() {
        User u = new User(7, "budi", "b@mail.com", "user", "p.jpg", "0812");
        assertThat(u.getId()).isEqualTo(7);
        assertThat(List.of(u.getUsername(), u.getEmail(), u.getRole(), u.getProfilePicture(), u.getPhoneNumber()))
                .containsExactly("budi", "b@mail.com", "user", "p.jpg", "0812");
        assertThat(u.getQuestionnaireResults()).isEmpty();

        PersonalData pd = new PersonalData();
        LifestyleData ld = new LifestyleData();
        RiskAnalysis ra = new RiskAnalysis();
        List<FamilyDiseaseHistory> fl = List.of(fam("Ibu"));
        List<PersonalDisease> pl = List.of(new PersonalDisease());
        u = new User();
        u.setId(1); u.setUsername("ani"); u.setEmail("a@mail.com"); u.setProfilePicture("x.jpg");
        u.setPhoneNumber("0899"); u.setPersonalData(pd); u.setLifestyleData(ld);
        u.setFamilyDiseaseHistoryList(fl); u.setPersonalDiseases(pl); u.setRiskAnalysis(ra);
        u.setRecommendation("rek"); u.setQuestionnaireResults(List.of());
        assertThat(u.getId()).isEqualTo(1);
        assertThat(List.of(u.getUsername(), u.getEmail(), u.getProfilePicture(), u.getPhoneNumber(), u.getRecommendation()))
                .containsExactly("ani", "a@mail.com", "x.jpg", "0899", "rek");
        assertThat(List.of(u.getPersonalData(), u.getLifestyleData(), u.getRiskAnalysis(),
                u.getFamilyDiseaseHistoryList(), u.getPersonalDiseases(), u.getQuestionnaireResults()))
                .containsExactly(pd, ld, ra, fl, pl, List.of());
    }

    @Test
    void userRecommendationParsing() {
        User u = new User();
        assertThat(u.getFoodRecommendations()).isEmpty();
        u.setRecommendation("");
        assertThat(u.getSleepRecommendations()).isEmpty();

        u.setRecommendation(String.join("\r\n", "- tanpa header", "Rekomendasi Makan:", "- Kurangi gula",
                "bukan bullet", "Rekomendasi Tidur:", "  - Tidur 8 jam  "));
        assertThat(u.getFoodRecommendations()).containsExactly("- Kurangi gula");
        assertThat(u.getSleepRecommendations()).containsExactly("- Tidur 8 jam");
        assertThat(u.getActivityRecommendations()).isEmpty();
        u.setRecommendation("Rekomendasi Aktivitas:\n- Jalan kaki");
        assertThat(u.getActivityRecommendations()).containsExactly("- Jalan kaki");
    }

    @Test
    void userListWrapper() {
        UserListWrapper w = new UserListWrapper();
        User budi = new User(1, "budi", "b@mail.com", "user", null, null);
        w.getUsers().add(budi);
        w.getUsers().add(new User(2, "ani", "a@mail.com", "user", null, null));

        assertThat(w.getUserById(2).getUsername()).isEqualTo("ani");
        assertThat(w.getUserById(99)).isNull();
        assertThat(w.getUserByUsername("budi")).isSameAs(budi);
        assertThat(w.getUserByUsername("x")).isNull();
        assertThat(w.getUserByUsername(null)).isNull();

        w.replaceUser(null);
        w.replaceUser(new User());
        assertThat(w.getUsers()).hasSize(2);

        FamilyDiseaseHistory ayah = fam("Ayah");
        LifestyleData ld = new LifestyleData();
        User upd = new User(1, "budi", "baru@mail.com", "admin", null, null);
        upd.setLifestyleData(ld);
        upd.setRecommendation("rek");
        upd.setFamilyDiseaseHistoryList(List.of(ayah));
        w.replaceUser(upd);
        assertThat(budi.getLifestyleData()).isSameAs(ld);
        assertThat(budi.getRecommendation()).isEqualTo("rek");
        assertThat(budi.getEmail()).isEqualTo("b@mail.com");
        assertThat(budi.getFamilyDiseaseHistoryList()).containsExactly(ayah);

        User upd2 = new User();
        upd2.setUsername("budi");
        upd2.setFamilyDiseaseHistoryList(List.of(ayah, fam("Ibu")));
        w.replaceUser(upd2);
        assertThat(budi.getLifestyleData()).isSameAs(ld);
        assertThat(budi.getRecommendation()).isEqualTo("rek");
        assertThat(budi.getFamilyDiseaseHistoryList()).extracting(FamilyDiseaseHistory::getRelation)
                .containsExactly("Ayah", "Ibu");

        User upd3 = new User();
        upd3.setUsername("ani");
        upd3.setFamilyDiseaseHistoryList(List.of());
        w.replaceUser(upd3);
        assertThat(w.getUserByUsername("ani").getFamilyDiseaseHistoryList()).isNull();

        User baru = new User(3, "citra", null, null, null, null);
        w.replaceUser(baru);
        assertThat(w.getUsers()).hasSize(3).last().isSameAs(baru);

        List<User> kosong = new ArrayList<>();
        w.setUsers(kosong);
        assertThat(w.getUsers()).isSameAs(kosong);
    }
}