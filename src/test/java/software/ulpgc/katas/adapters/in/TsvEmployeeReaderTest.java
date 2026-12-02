package software.ulpgc.katas.adapters.in;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;
import software.ulpgc.katas.infraestructure.adapters.IN.TsvEmployeeReader;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TsvEmployeeReaderTest {

    private static final String HEADER = "name\tbirthdate\tgender\tdepartment\tsalary";

    private static List<Employee> load(String content) {
        return new TsvEmployeeReader(new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8))).load();
    }

    // ---------- Casos base ----------
    @Test
    void empty_input_returns_empty_list() {
        assertTrue(load("").isEmpty());
    }

    @Test
    void only_header_returns_empty_list() {
        assertTrue(load(HEADER).isEmpty());
    }

    @Test
    void header_plus_one_line_returns_one_employee() {
        List<Employee> employees = load(HEADER + "\nAna\t1985-03-12\tFemale\tSales\t32000");
        assertEquals(List.of(new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000)), employees);
    }

    // ---------- Casos límite ----------
    @Test
    void first_line_is_always_skipped_even_if_it_is_data() {
        List<Employee> employees = load("Ana\t1985-03-12\tFemale\tSales\t32000\nLuis\t1990-01-01\tMale\tSales\t30000");
        assertEquals(1, employees.size());
        assertEquals("Luis", employees.getFirst().name());
    }

    @Test
    void blank_lines_are_ignored() {
        List<Employee> employees = load(HEADER + "\n\n   \nAna\t1985-03-12\tFemale\tSales\t32000\n\n");
        assertEquals(1, employees.size());
    }

    @Test
    void windows_line_endings_are_supported() {
        List<Employee> employees = load(HEADER + "\r\nAna\t1985-03-12\tFemale\tSales\t32000\r\nLuis\t1990-01-01\tMale\tSales\t30000\r\n");
        assertEquals(2, employees.size());
        assertEquals(30000, employees.get(1).salary());
    }

    @Test
    void all_invalid_lines_return_empty_list() {
        assertTrue(load(HEADER + "\nbad line\nAna\tnot-a-date\tFemale\tSales\t1\nAna\t1985-03-12\tFemale\tSales\tabc").isEmpty());
    }

    @Test
    void utf8_characters_are_preserved() {
        Employee e = load(HEADER + "\nLucía Fernández Díaz Ñ\t1992-11-03\tFemale\tMarketing\t29500").getFirst();
        assertEquals("Lucía Fernández Díaz Ñ", e.name());
    }

    // ---------- Caso general ----------
    @Test
    void invalid_lines_are_skipped_and_valid_lines_kept_in_order() {
        String content = String.join("\n",
                HEADER,
                "Ana\t1985-03-12\tFemale\tSales\t32000",
                "Linea\tsin\tcampos",
                "Carlos\t1979-07-25\tMale\tEngineering\t54000",
                "Pepe\t1979-02-30\tMale\tEngineering\t54000",
                "Lucía\t1992-11-03\tFemale\tMarketing\t29500");
        List<Employee> employees = load(content);

        assertEquals(List.of("Ana", "Carlos", "Lucía"), employees.stream().map(Employee::name).toList());
    }

    @Test
    void returned_list_is_unmodifiable() {
        List<Employee> employees = load(HEADER + "\nAna\t1985-03-12\tFemale\tSales\t32000");
        assertThrows(UnsupportedOperationException.class, () -> employees.add(employees.getFirst()));
    }
}
