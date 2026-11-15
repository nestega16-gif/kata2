package software.ulpgc.katas.architecture.ports;

import software.ulpgc.katas.architecture.model.Employee;

public interface EmployeeDeserializer {
    public Employee serialize(String employee);
}
