package software.ulpgc.katas.architecture.ports;

import software.ulpgc.katas.architecture.model.Employee;

import java.util.List;

public interface EmployeeWriter {
    public void write(List<Employee> employees);
}
