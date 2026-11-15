package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeDeserializer;

public class TSVEmployeeDeserializer implements EmployeeDeserializer {
    @Override
    public Employee serialize(String employee) {
        return serialize(employee.split("\t"));
    }

    private Employee serialize(String[] employeeFields) {
        return Employee.of(employeeFields[0], employeeFields[1], employeeFields[2], employeeFields[3], employeeFields[4]);
    }
}
