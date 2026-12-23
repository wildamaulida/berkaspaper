package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class MedicineReminderTest {

    @Test
    void shouldInitializeAnIndependentMedicineList() {
        // Arrange
        MedicineReminder first = new MedicineReminder();
        MedicineReminder second = new MedicineReminder();

        // Assert
        assertThat(first.getMedicines()).isEmpty();
        assertThat(first.getMedicines()).isNotSameAs(second.getMedicines());
    }

    @Test
    void shouldRetainReminderFieldsAndMedicineCollection() {
        // Arrange
        MedicineReminder reminder = new MedicineReminder("Obat pagi", "07:30", "Senin-Jumat");
        List<String> medicines = List.of("Obat A", "Obat B");

        // Act
        reminder.setName("Obat malam");
        reminder.setTime("20:00");
        reminder.setDose("Setiap hari");
        reminder.setMedicines(medicines);

        // Assert
        assertThat(reminder.getName()).isEqualTo("Obat malam");
        assertThat(reminder.getTime()).isEqualTo("20:00");
        assertThat(reminder.getDose()).isEqualTo("Setiap hari");
        assertThat(reminder.getMedicines()).isSameAs(medicines).containsExactly("Obat A", "Obat B");
    }
}
