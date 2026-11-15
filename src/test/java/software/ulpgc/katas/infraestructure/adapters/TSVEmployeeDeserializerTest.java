package software.ulpgc.katas.infraestructure.adapters;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TSVEmployeeDeserializerTest {

    @Test
    void serialize_parses_tab_separated_line() {
        Employee employee = new TSVEmployeeDeserializer().serialize("Ana\t1985-03-12\tFemale\tSales\t32000");
        assertEquals(new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000), employee);
    }

    @Test
    void serialize_throws_when_line_has_missing_fields() {
        assertThrows(RuntimeException.class, () -> new TSVEmployeeDeserializer().serialize("Ana\t1985-03-12"));
    }
}
