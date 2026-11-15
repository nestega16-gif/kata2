package software.ulpgc.katas.infraestructure.adapters;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InputStreamEmployeeLoaderTest {

    private static ByteArrayInputStream stream(String content) {
        return new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void load_skips_header_and_parses_employees() {
        var in = stream("name\tbirthdate\tgender\tdepartment\tsalary\nAna\t1985-03-12\tFemale\tSales\t32000\n");

        List<Employee> employees = new InputStreamEmployeeLoader(in, new TSVEmployeeDeserializer()).load();

        assertEquals(List.of(
                new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000)
        ), employees);
    }

    @Test
    void load_returns_empty_list_when_stream_is_empty() {
        assertTrue(new InputStreamEmployeeLoader(stream(""), new TSVEmployeeDeserializer()).load().isEmpty());
    }
}
