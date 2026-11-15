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

class FileEmployeeWriterTest {

    @TempDir
    Path tempDir;

    private final List<Employee> employees = List.of(
            new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000),
            new Employee("Carlos", LocalDate.of(1979, 7, 25), Gender.Male, "Engineering", 54000));

    @Test
    void write_creates_file_with_header_and_one_line_per_employee() throws Exception {
        Path file = tempDir.resolve("out.tsv");

        new FileEmployeeWriter(file).write(employees);

        assertEquals(List.of(
                "name\tbirthdate\tgender\tdepartment\tsalary",
                "Ana\t1985-03-12\tfemale\tSales\t32000",
                "Carlos\t1979-07-25\tmale\tEngineering\t54000"
        ), Files.readAllLines(file));
    }

    @Test
    void write_with_empty_list_writes_only_header() throws Exception {
        Path file = tempDir.resolve("out.tsv");

        new FileEmployeeWriter(file).write(List.of());

        assertEquals(List.of("name\tbirthdate\tgender\tdepartment\tsalary"), Files.readAllLines(file));
    }

    @Test
    void written_file_can_be_read_back() {
        Path file = tempDir.resolve("roundtrip.tsv");

        new FileEmployeeWriter(file).write(employees);

        assertEquals(employees, new FileEmployeeLoader(file).load());
    }
}
