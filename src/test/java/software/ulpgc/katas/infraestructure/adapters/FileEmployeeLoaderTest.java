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

class FileEmployeeLoaderTest {

    @TempDir
    Path tempDir;

    private Path tsv(String... lines) throws Exception {
        Path file = tempDir.resolve("employees.tsv");
        Files.write(file, List.of(lines));
        return file;
    }

    @Test
    void load_skips_header_and_parses_employees() throws Exception {
        Path file = tsv(
                "name\tbirthdate\tgender\tdepartment\tsalary",
                "Ana\t1985-03-12\tFemale\tSales\t32000",
                "Carlos\t1979-07-25\tMale\tEngineering\t54000");

        List<Employee> employees = new FileEmployeeLoader(file).load();

        assertEquals(List.of(
                new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000),
                new Employee("Carlos", LocalDate.of(1979, 7, 25), Gender.Male, "Engineering", 54000)
        ), employees);
    }

    @Test
    void load_returns_empty_list_when_only_header() throws Exception {
        Path file = tsv("name\tbirthdate\tgender\tdepartment\tsalary");
        assertTrue(new FileEmployeeLoader(file).load().isEmpty());
    }

    @Test
    void load_throws_when_file_does_not_exist() {
        Path missing = tempDir.resolve("missing.tsv");
        assertThrows(RuntimeException.class, () -> new FileEmployeeLoader(missing).load());
    }

    @Test
    void load_reads_project_input_file() {
        Path input = Path.of("src", "main", "resources", "employee-in.tsv");
        List<Employee> employees = new FileEmployeeLoader(input).load();
        assertFalse(employees.isEmpty());
        assertEquals("Ana García López", employees.getFirst().name());
    }
}
