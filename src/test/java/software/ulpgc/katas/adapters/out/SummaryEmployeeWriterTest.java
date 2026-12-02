package software.ulpgc.katas.adapters.out;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;
import software.ulpgc.katas.infraestructure.adapters.OUT.SummaryEmployeeWriter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SummaryEmployeeWriterTest {

    @TempDir
    Path tmp;

    private static Employee employee(String department, long salary) {
        return new Employee("X", LocalDate.of(1990, 1, 1), Gender.Male, department, salary);
    }

    private static String line(String department, double average) {
        return String.format("Salario medio del departemento de %s: %.2f", department, average);
    }

    private String writeAndRead(List<Employee> employees) throws Exception {
        Path out = tmp.resolve("summary.txt");
        new SummaryEmployeeWriter(out).write(employees);
        return Files.readString(out);
    }

    // ---------- Casos base ----------
    @Test
    void empty_list_writes_empty_file() throws Exception {
        assertEquals("", writeAndRead(List.of()));
    }

    @Test
    void single_employee_writes_its_salary_as_average() throws Exception {
        assertEquals(line("SALES", 32000), writeAndRead(List.of(employee("Sales", 32000))).strip());
    }

    // ---------- Casos límite ----------
    @Test
    void average_is_rounded_to_two_decimals() throws Exception {
        String content = writeAndRead(List.of(employee("Sales", 1), employee("Sales", 1), employee("Sales", 2)));
        assertEquals(line("SALES", 4.0 / 3), content.strip());
    }

    @Test
    void department_name_is_written_in_upper_case() throws Exception {
        assertTrue(writeAndRead(List.of(employee("eNgInEeRiNg", 100))).contains("ENGINEERING"));
    }

    @Test
    void writing_to_a_directory_throws_InvalidSourceException() {
        assertThrows(InvalidSourceException.class,
                () -> new SummaryEmployeeWriter(tmp).write(List.of(employee("Sales", 1))));
    }

    // ---------- Caso general ----------
    @Test
    void each_department_is_written_on_its_own_line() throws Exception {
        String content = writeAndRead(List.of(
                employee("Sales", 30000), employee("Sales", 34000),
                employee("Engineering", 50000), employee("Engineering", 58000),
                employee("Finance", 41000)));

        assertEquals(3, content.lines().count(), "Se esperaba una línea por departamento:\n" + content);
        assertTrue(content.contains(line("SALES", 32000)));
        assertTrue(content.contains(line("ENGINEERING", 54000)));
        assertTrue(content.contains(line("FINANCE", 41000)));
    }
}
