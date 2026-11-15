package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeLoader;
import software.ulpgc.katas.architecture.ports.EmployeeSerializer;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.List;

public class URLFileEmployeeLoader implements EmployeeLoader {
    private final URL url;
    public URLFileEmployeeLoader(URL employeesUrl) {
        url = employeesUrl;
    }


    @Override
    public List<Employee> load() {
        try(InputStream in = url.openStream()) {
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
