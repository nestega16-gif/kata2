package software.ulpgc.katas.adapters.out;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;
import software.ulpgc.katas.infraestructure.adapters.IN.FileEmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;
import software.ulpgc.katas.infraestructure.adapters.OUT.FileEmployeeWriter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileEmployeeWriterTest {

    private static final String HEADER = "name\tbirthdate\tgender\tdepartment\tsalary";

    @TempDir
    Path tmp;

    private final Employee ana = new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000);
    private final Employee carlos = new Employee("Carlos", LocalDate.of(1979, 7, 25), Gender.Male, "Engineering", 54000);

    private String writeAndRead(List<Employee> employees) throws Exception {
        Path out = tmp.resolve("out.tsv");
        new FileEmployeeWriter(out).write(employees);
        return Files.readString(out);
    }

    // ---------- Casos base ----------
    @Test
    void empty_list_writes_only_header() throws Exception {
        assertEquals(HEADER, writeAndRead(List.of()));
    }

    @Test
    void single_employee_is_written_after_header() throws Exception {
        assertEquals(HEADER + "\nAna\t1985-03-12\tfemale\tSales\t32000", writeAndRead(List.of(ana)));
    }

    // ---------- Casos límite ----------
    @Test
    void unknown_gender_is_written_as_empty_field() throws Exception {
        Employee e = new Employee("X", LocalDate.of(2000, 2, 29), Gender.Unknown, "Ops", 0);
        assertEquals(HEADER + "\nX\t2000-02-29\t\tOps\t0", writeAndRead(List.of(e)));
    }

    @Test
    void utf8_characters_are_preserved() throws Exception {
        Employee e = new Employee("Lucía Ñúñez", LocalDate.of(1992, 11, 3), Gender.Female, "Márketing", 29500);
        assertTrue(writeAndRead(List.of(e)).contains("Lucía Ñúñez\t1992-11-03\tfemale\tMárketing\t29500"));
    }

    @Test
    void existing_file_is_overwritten() throws Exception {
        Path out = tmp.resolve("out.tsv");
        Files.writeString(out, "contenido antiguo que debe desaparecer");
        new FileEmployeeWriter(out).write(List.of(ana));
        assertFalse(Files.readString(out).contains("antiguo"));
    }

    @Test
    void writing_to_a_directory_throws_InvalidSourceException() {
        assertThrows(InvalidSourceException.class, () -> new FileEmployeeWriter(tmp).write(List.of(ana)));
    }

    // ---------- Caso general ----------
    @Test
    void several_employees_are_written_one_per_line_in_order() throws Exception {
        String content = writeAndRead(List.of(ana, carlos));
        assertEquals(List.of(HEADER,
                        "Ana\t1985-03-12\tfemale\tSales\t32000",
                        "Carlos\t1979-07-25\tmale\tEngineering\t54000"),
                content.lines().toList());
    }

    @Test
    void written_file_can_be_read_back() throws Exception {
        Path out = tmp.resolve("roundtrip.tsv");
        List<Employee> employees = List.of(ana, carlos);
        new FileEmployeeWriter(out).write(employees);
        assertEquals(employees, new FileEmployeeReader(out).load());
    }
}
