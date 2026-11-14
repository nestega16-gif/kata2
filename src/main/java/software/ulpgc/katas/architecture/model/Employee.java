package software.ulpgc.katas.architecture.model;

import java.time.LocalDate;
import java.util.List;

public record Employee(String name, LocalDate birthdate, Gender gender, String department, long salary) {
    public static long getAverageSalary(List<Employee> employeeList1) {
        return (long) employeeList1.stream().mapToLong(Employee::salary).average().orElse(0);
    }
}
