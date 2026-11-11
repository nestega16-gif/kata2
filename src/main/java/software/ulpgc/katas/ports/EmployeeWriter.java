package software.ulpgc.katas.ports;

import software.ulpgc.katas.model.Employee;

import java.util.List;

public interface EmployeeWriter {
    public void write(List<Employee> employees);
}
