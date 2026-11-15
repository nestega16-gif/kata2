package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class InputFileTest {

    private static final Path INPUT = Path.of("src", "main", "resources", "employee-in.tsv");

    @Test
    void input_file_exists_and_is_readable() {
        assertTrue(Files.isRegularFile(INPUT), "No existe el fichero de entrada: " + INPUT.toAbsolutePath());
        assertTrue(Files.isReadable(INPUT));
    }

    @Test
    void input_file_starts_with_expected_header() throws Exception {
        String header = Files.readAllLines(INPUT).getFirst();
        assertEquals("name\tbirthdate\tgender\tdepartment\tsalary", header);
    }

    @Test
    void every_line_has_five_tab_separated_fields() throws Exception {
        Files.readAllLines(INPUT).stream()
                .filter(line -> !line.isBlank())
                .forEach(line -> assertEquals(5, line.split("\t").length, "Línea mal formada: " + line));
    }
}
