package software.ulpgc.katas.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class urlEmployeeReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void load_reads_employees_from_url() throws Exception {
        Path file = tempDir.resolve("employees.tsv");
        Files.write(file, List.of(
                "name\tbirthdate\tgender\tdepartment\tsalary",
                "Ana\t1985-03-12\tFemale\tSales\t32000"));

        List<Employee> employees = new urlEmployeeReader(file.toUri().toURL()).load();

        assertEquals(List.of(
                Employee.of("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000)
        ), employees);
    }

    @Test
    void load_throws_when_url_cannot_be_opened() throws Exception {
        var missing = tempDir.resolve("missing.tsv").toUri().toURL();
        assertThrows(RuntimeException.class, () -> new urlEmployeeReader(missing).load());
    }
}
