package software.ulpgc.katas.model;

import java.time.LocalDate;

public record Employee(String name, LocalDate birthdate, Gender gender, String department, long salary) {

    public static Employee of(String name, LocalDate birthdate, Gender gender, String department, long salary) {
        return new Employee(name, birthdate, gender, department, salary);
    }

    public Employee incrementSalary(long incrementation) {
        return new Employee(name, birthdate, gender, department, salary + incrementation);
    }
}
