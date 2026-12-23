package Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class MedicineReminderTest {
    @Test
    void testConstructorParam() {
        MedicineReminder r = new MedicineReminder("Pagi", "07:00", "Senin, Rabu, Jumat");

        assertEquals("Pagi", r.getName());
        assertEquals("07:00", r.getTime());
        assertEquals("Senin, Rabu, Jumat", r.getDose());
        assertNotNull(r.getMedicines());
        assertTrue(r.getMedicines().isEmpty());
    }

    @Test
    void testSetterGetter() {
        MedicineReminder r = new MedicineReminder();
        List<String> obat = Arrays.asList("Amlodipine", "Vitamin D");

        r.setName("Malam");
        r.setTime("21.00");
        r.setDose("Setiap hari");
        r.setMedicines(obat);

        assertEquals("Malam", r.getName());
        assertEquals("21.00", r.getTime());
        assertEquals("Setiap hari", r.getDose());
        assertEquals(2, r.getMedicines().size());
        assertEquals("Amlodipine", r.getMedicines().get(0));
    }
}
