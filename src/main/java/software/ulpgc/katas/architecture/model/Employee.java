package software.ulpgc.katas.architecture.model;

import java.time.LocalDate;
import java.util.List;

public record Employee(String name, LocalDate birthdate, Gender gender, String department, long salary) {
    public static long getAverageSalary(List<Employee> employeeList1) {
        return (long) employeeList1.stream().mapToLong(Employee::salary).average().orElse(0);
    }

    public static List<Employee> incrementSalary(List<Employee> employees, long salaryIncrementation) {
        return employees.stream().map(e -> Employee.of(e, e.salary+salaryIncrementation)).toList();
    }

    public static Employee of(Employee e, long salary) {
        return new Employee(e.name(), e.birthdate, e.gender, e.department, salary);
    }

    public static Employee of(String name, String birthdate, String gender, String department, String salary){
        return new Employee(name, LocalDate.parse(birthdate), Gender.of(gender), department, Long.parseLong(salary));
    }
}
