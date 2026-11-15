package software.ulpgc.katas.infraestructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class URLFileEmployeeLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void load_reads_employees_from_url() throws Exception {
        Path file = tempDir.resolve("employees.tsv");
        Files.write(file, List.of(
                "name\tbirthdate\tgender\tdepartment\tsalary",
                "Ana\t1985-03-12\tFemale\tSales\t32000"));

        List<Employee> employees = new URLFileEmployeeLoader(file.toUri().toURL()).load();

        assertEquals(List.of(
                new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000)
        ), employees);
    }

    @Test
    void load_throws_when_url_cannot_be_opened() throws Exception {
        var missing = tempDir.resolve("missing.tsv").toUri().toURL();
        assertThrows(RuntimeException.class, () -> new URLFileEmployeeLoader(missing).load());
    }
}
