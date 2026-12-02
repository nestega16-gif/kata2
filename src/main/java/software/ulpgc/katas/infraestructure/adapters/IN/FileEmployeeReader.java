package software.ulpgc.katas.infraestructure.adapters.IN;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;

import java.io.*;
import java.nio.file.Path;
import java.util.List;

public class FileEmployeeReader implements EmployeeReader {
    private final Path pathName;

    public FileEmployeeReader(Path pathName) {
        this.pathName = pathName;
    }

    @Override
    public List<Employee> load() {
        try (InputStream in = new FileInputStream(pathName.toFile())) {
            return new TsvEmployeeReader(in).load();
        } catch (IOException e) {
            throw new InvalidSourceException("No se pudo acceder al fichero");
        }
    }

}