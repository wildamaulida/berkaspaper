package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MedicineReminderTest {

    @Test
    void shouldInitializeMedicineListForBothConstructors() {
        assertThat(new MedicineReminder().getMedicines()).isEmpty();
        assertThat(new MedicineReminder("morning", "08:00", "daily").getMedicines()).isEmpty();
    }

    @Test
    void shouldStoreReminderFieldsAndMedicineList() {
        MedicineReminder reminder = new MedicineReminder("morning", "08:00", "daily");
        List<String> medicines = new ArrayList<>();
        medicines.add("Medicine A");

        reminder.setName("evening");
        reminder.setTime("20:30");
        reminder.setDose("twice daily");
        reminder.setMedicines(medicines);

        assertThat(reminder.getName()).isEqualTo("evening");
        assertThat(reminder.getTime()).isEqualTo("20:30");
        assertThat(reminder.getDose()).isEqualTo("twice daily");
        assertThat(reminder.getMedicines()).isSameAs(medicines)
                .containsExactly("Medicine A");
    }
}
