package software.ulpgc.katas.infraestructure.adapters.IN;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;

public class UrlEmployeeReader implements EmployeeReader {
    private final URL url;

    public UrlEmployeeReader(URL url) {
        this.url = url;
    }

    @Override
    public List<Employee> load() {
        try(InputStream in = url.openStream()) {
            return new TsvEmployeeReader(in).load();
        } catch (IOException e) {
            throw new InvalidSourceException("No se pudo abrir la URL");
        }
    }

}
