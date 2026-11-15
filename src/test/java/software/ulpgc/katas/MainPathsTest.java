package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MainPathsTest {

    private static Path staticPath(String fieldName) throws Exception {
        Field field = Main.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (Path) field.get(null);
    }

    @Test
    void input_file_exists_and_is_readable() throws Exception {
        Path input = staticPath("EMPLOYEES_INPUT_FILE");
        assertTrue(Files.isRegularFile(input), "No existe el fichero de entrada: " + input.toAbsolutePath());
        assertTrue(Files.isReadable(input));
    }

    @Test
    void input_file_starts_with_expected_header() throws Exception {
        Path input = staticPath("EMPLOYEES_INPUT_FILE");
        String header = Files.readAllLines(input).getFirst();
        assertEquals("name\tbirthdate\tgender\tdepartment\tsalary", header);
    }

    @Test
    void output_file_directory_exists_and_is_writable() throws Exception {
        Path output = staticPath("EMPLOYEES_OUPUT_FILE");
        Path parent = output.toAbsolutePath().getParent();
        assertTrue(Files.isDirectory(parent), "No existe el directorio de salida: " + parent);
        assertTrue(Files.isWritable(parent));
    }

    @Test
    void output_file_does_not_overwrite_input_file() throws Exception {
        assertNotEquals(
                staticPath("EMPLOYEES_INPUT_FILE").toAbsolutePath().normalize(),
                staticPath("EMPLOYEES_OUPUT_FILE").toAbsolutePath().normalize());
    }
}
