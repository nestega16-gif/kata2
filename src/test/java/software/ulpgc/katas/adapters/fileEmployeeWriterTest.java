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

class fileEmployeeWriterTest {

    @TempDir
    Path tempDir;

    private final List<Employee> employees = List.of(
            Employee.of("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000),
            Employee.of("Carlos", LocalDate.of(1979, 7, 25), Gender.Male, "Engineering", 54000));

    @Test
    void write_creates_file_with_header_and_one_line_per_employee() throws Exception {
        Path file = tempDir.resolve("out.tsv");

        new fileEmployeeWriter(file).write(employees);

        assertEquals(List.of(
                "name\tbirthdate\tgender\tdepartment\tsalary",
                "Ana\t1985-03-12\tFemale\tSales\t32000",
                "Carlos\t1979-07-25\tMale\tEngineering\t54000"
        ), Files.readAllLines(file));
    }

    @Test
    void write_with_empty_list_writes_only_header() throws Exception {
        Path file = tempDir.resolve("out.tsv");

        new fileEmployeeWriter(file).write(List.of());

        assertEquals(List.of("name\tbirthdate\tgender\tdepartment\tsalary"), Files.readAllLines(file));
    }

    @Test
    void written_file_can_be_read_back() {
        Path file = tempDir.resolve("roundtrip.tsv");

        new fileEmployeeWriter(file).write(employees);

        assertEquals(employees, new fileEmployeeReader(file).load());
    }
}
