package software.ulpgc.katas.ports;

import software.ulpgc.katas.model.Employee;

import java.io.IOException;
import java.util.List;

public interface EmployeeReader{
    List<Employee> load() throws RuntimeException;
}
