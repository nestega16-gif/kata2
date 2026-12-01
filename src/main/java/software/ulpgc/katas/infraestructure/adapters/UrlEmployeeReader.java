package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeReader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class UrlEmployeeReader implements EmployeeReader {
    private final URL url;

    public UrlEmployeeReader(URL url) {
        this.url = url;
    }

    @Override
    public List<Employee> load() {
        try(InputStream inputStream = url.openStream()) {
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
