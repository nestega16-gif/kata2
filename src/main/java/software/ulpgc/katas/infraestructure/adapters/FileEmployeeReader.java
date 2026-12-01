package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeReader;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileEmployeeReader implements EmployeeReader {
    private final String pathName;

    public FileEmployeeReader(String pathName) {
        this.pathName = pathName;
    }

    @Override
    public List<Employee> load() {
        try(InputStream inputStream = new FileInputStream(pathName)) {
            return loadFrom(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Employee> loadFrom(InputStream inputStream) {
        return loadFrom(new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)));
    }

    private List<Employee> loadFrom(BufferedReader reader) {
        return reader.lines().skip(1).map(TsvParser::parse).toList();
    }


}
