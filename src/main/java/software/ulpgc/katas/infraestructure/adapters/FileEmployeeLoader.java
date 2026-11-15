package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeLoader;
import software.ulpgc.katas.architecture.ports.EmployeeSerializer;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public class FileEmployeeLoader implements EmployeeLoader {
    private final Path filePath;
    public FileEmployeeLoader(Path path) {
        filePath = path;
    }

    @Override
    public List<Employee> load() {
        try(InputStream in = new FileInputStream(filePath.toFile())) {
            return load(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static final EmployeeSerializer EMPLOYEE_SERIALIZER = new TSVEmployeeSerializer();
    private List<Employee> load(InputStream in) {
        EmployeeLoader inputStreamEmployeeLoader = new InputStreamEmployeeLoader(in, EMPLOYEE_SERIALIZER);
        return inputStreamEmployeeLoader.load();
    }



}
