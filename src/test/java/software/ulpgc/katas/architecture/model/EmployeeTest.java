package software.ulpgc.katas.architecture.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    private final Employee ana = new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000);
    private final Employee carlos = new Employee("Carlos", LocalDate.of(1979, 7, 25), Gender.Male, "Engineering", 54000);

    @Test
    void of_parses_employee_from_text_fields() {
        assertEquals(ana, Employee.of("Ana", "1985-03-12", "Female", "Sales", "32000"));
    }

    @Test
    void of_with_salary_returns_copy_with_new_salary() {
        Employee copy = Employee.of(ana, 40000);
        assertEquals(40000, copy.salary());
        assertEquals(ana.name(), copy.name());
        assertEquals(ana.birthdate(), copy.birthdate());
        assertEquals(ana.gender(), copy.gender());
        assertEquals(ana.department(), copy.department());
    }

    @Test
    void incrementSalary_increments_salary_of_every_employee() {
        List<Employee> incremented = Employee.incrementSalary(List.of(ana, carlos), 100);
        assertEquals(List.of(Employee.of(ana, 32100), Employee.of(carlos, 54100)), incremented);
    }

    @Test
    void incrementSalary_does_not_modify_originals() {
        Employee.incrementSalary(List.of(ana), 100);
        assertEquals(32000, ana.salary());
    }

    @Test
    void getAverageSalary_returns_average_of_salaries() {
        assertEquals(43000, Employee.getAverageSalary(List.of(ana, carlos)));
    }

    @Test
    void getAverageSalary_returns_zero_for_empty_list() {
        assertEquals(0, Employee.getAverageSalary(List.of()));
    }
}
