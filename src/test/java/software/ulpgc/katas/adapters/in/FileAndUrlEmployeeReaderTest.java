package software.ulpgc.katas.adapters.in;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.infraestructure.adapters.IN.FileEmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.IN.UrlEmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileAndUrlEmployeeReaderTest {

    private static final String CONTENT =
            "name\tbirthdate\tgender\tdepartment\tsalary\n" +
            "Ana\t1985-03-12\tFemale\tSales\t32000\n" +
            "Carlos\t1979-07-25\tMale\tEngineering\t54000\n";

    @TempDir
    Path tmp;

    private Path file(String content) throws Exception {
        Path f = tmp.resolve("employees.tsv");
        Files.writeString(f, content);
        return f;
    }

    // ---------- FileEmployeeReader ----------
    @Test
    void file_reader_loads_employees_from_file() throws Exception {
        List<Employee> employees = new FileEmployeeReader(file(CONTENT)).load();
        assertEquals(List.of("Ana", "Carlos"), employees.stream().map(Employee::name).toList());
    }

    @Test
    void file_reader_on_empty_file_returns_empty_list() throws Exception {
        assertTrue(new FileEmployeeReader(file("")).load().isEmpty());
    }

    @Test
    void file_reader_on_missing_file_throws_InvalidSourceException() {
        assertThrows(InvalidSourceException.class,
                () -> new FileEmployeeReader(tmp.resolve("no-existe.tsv")).load());
    }

    @Test
    void file_reader_on_directory_throws_InvalidSourceException() {
        assertThrows(InvalidSourceException.class, () -> new FileEmployeeReader(tmp).load());
    }

    @Test
    void file_reader_loads_project_input_file() {
        List<Employee> employees = new FileEmployeeReader(Path.of("src", "main", "resources", "employee-in.tsv")).load();
        assertFalse(employees.isEmpty());
    }

    // ---------- UrlEmployeeReader (usa file:// para no depender de la red) ----------
    @Test
    void url_reader_loads_employees_from_url() throws Exception {
        List<Employee> employees = new UrlEmployeeReader(file(CONTENT).toUri().toURL()).load();
        assertEquals(2, employees.size());
        assertEquals(54000, employees.get(1).salary());
    }

    @Test
    void url_reader_on_unreachable_resource_throws_InvalidSourceException() throws Exception {
        assertThrows(InvalidSourceException.class,
                () -> new UrlEmployeeReader(tmp.resolve("no-existe.tsv").toUri().toURL()).load());
    }
}
