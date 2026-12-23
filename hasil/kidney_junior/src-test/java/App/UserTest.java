package App;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

public class UserTest {
    @Test
    void testConstructionDanId() {
        User u1 = new User();
        assertNotNull(u1.getId());

        User u2 = new User("peserta", "peserta@gmail.com", "12345");
        assertNotNull(u2.getId());
        assertEquals("peserta", u2.getUsername());
        assertEquals("peserta@gmail.com", u2.getEmail());
        assertEquals("12345", u2.getPassword());
    }

    @Test
    void testConstructorDanCopyFrom() {
        User asli = new User("peserta", "peserta@gmail.com", "pw");
        asli.setPhoneNumber("082135261282");
        asli.setTreatmentType("CAPD");

        User salinan = new User(asli);
        assertNotSame(asli, salinan);
        assertEquals(asli.getId(), salinan.getId());
        assertEquals("peserta", salinan.getUsername());
        assertEquals("CAPD", salinan.getTreatmentType());

        User target = new User();
        target.copyFrom(asli);
        assertEquals("peserta@gmail.com", target.getEmail());
        assertEquals("082135261282", target.getPhoneNumber());
    }

    @Test
    void testSetterGetter() {
        User u = new User();
        u.setId("id-1");
        u.setUsername("peserta");
        u.setEmail("peserta@gmail.com");
        u.setDateOfBirth("2003-08-28");
        u.setProfileImagePath("assets/profile.jpg");

        assertEquals("id-1", u.getId());
        assertEquals("peserta", u.getUsername());
        assertEquals("peserta@gmail.com", u.getEmail());
        assertEquals("2003-08-28", u.getDateOfBirth());
        assertEquals("assets/profile.jpg", u.getProfileImagePath());
    }

    @Test
    void testUserDataBedaTiapTreatment() {
        User u = new User();
        u.setTreatmentType("CAPD");
        UserData dataCapd = u.getUserData();

        u.setTreatmentType("Hemodialisis");
        assertNotSame(dataCapd, u.getUserData());

        // balik ke CAPD, datanya harus yang lama
        u.setTreatmentType("CAPD");
        assertSame(dataCapd, u.getUserData());
    }

    @Test
    void testSetUserData() {
        User u = new User();
        u.setTreatmentType("Transplantasi");
        UserData baru = new UserData();

        u.setUserData(baru);

        assertSame(baru, u.getUserData());
    }

    @Test
    void testSetUserDataTanpaTreatmentDiabaikan() {
        User u = new User();
        UserData baru = new UserData();

        u.setUserData(baru);

        assertNotNull(u.getUserData());
        assertNotSame(baru, u.getUserData());
    }
}
