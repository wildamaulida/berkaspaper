package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MedicineReminderTest {

    @Test
    void shouldInitializeMedicineListForBothConstructors() {
        MedicineReminder empty = new MedicineReminder();
        MedicineReminder reminder = new MedicineReminder("Pagi", "08:00", "Senin-Jumat");

        assertThat(empty.getMedicines()).isEmpty();
        assertThat(reminder.getName()).isEqualTo("Pagi");
        assertThat(reminder.getTime()).isEqualTo("08:00");
        assertThat(reminder.getDose()).isEqualTo("Senin-Jumat");
        assertThat(reminder.getMedicines()).isEmpty();
    }

    @Test
    void shouldUpdateReminderFieldsAndPreserveTheAssignedMedicineList() {
        MedicineReminder reminder = new MedicineReminder();
        List<String> medicines = new ArrayList<>();
        medicines.add("Obat A");
        medicines.add("Obat B");
        reminder.setName("Malam");
        reminder.setTime("20:30");
        reminder.setDose("Setiap hari");
        reminder.setMedicines(medicines);

        assertThat(reminder.getName()).isEqualTo("Malam");
        assertThat(reminder.getTime()).isEqualTo("20:30");
        assertThat(reminder.getDose()).isEqualTo("Setiap hari");
        assertThat(reminder.getMedicines()).isSameAs(medicines).containsExactly("Obat A", "Obat B");
    }
}
