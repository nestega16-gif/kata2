package software.ulpgc.katas.adapters;

import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;
import software.ulpgc.katas.ports.EmployeeReader;

import java.io.*;
import java.time.LocalDate;
import java.util.List;

import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles.parameters;

public class fileEmployeeReader implements EmployeeReader {
    private final String fileName;
    public fileEmployeeReader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Employee> load() {
        try(InputStream in = new FileInputStream(fileName)) {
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
                .map(this::toEmployee).toList();
    }

    private Employee toEmployee(String line) {
        return toEmployee(line.split("/t"));
    }

    private Employee toEmployee(String[] line) {
        return Employee.of(line[0], LocalDate.parse(line[1]), Gender.of(line[2]), line[3], Long.parseLong(line[4]));
    }
}
