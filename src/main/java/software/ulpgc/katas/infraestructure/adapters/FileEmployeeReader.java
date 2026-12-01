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
        try (InputStream in = new FileInputStream(pathName)) {
            return new TsvEmployeeReader(in).load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}