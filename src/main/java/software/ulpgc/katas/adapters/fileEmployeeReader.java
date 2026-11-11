package software.ulpgc.katas.adapters;

import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;
import software.ulpgc.katas.ports.EmployeeReader;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class fileEmployeeReader implements EmployeeReader {
    private final Path path;
    public fileEmployeeReader(Path path) {
        this.path = path;
    }

    @Override
    public List<Employee> load() {
        try(InputStream in =  Files.newInputStream(path)) {
            return loadFrom(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Employee> loadFrom(InputStream in) throws IOException {
        return loadFrom(new InputStreamReader(in));
    }

    private List<Employee> loadFrom(Reader reader) throws IOException {
        return reader.readAllLines()
                .stream()
                .skip(1)
                .map(this::toEmployee).toList();
    }

    private Employee toEmployee(String line) {
        return toEmployee(line.split("\t"));
    }

    private Employee toEmployee(String[] line) {
        return Employee.of(line[0], LocalDate.parse(line[1]), Gender.of(line[2]), line[3], Long.parseLong(line[4]));
    }
}
