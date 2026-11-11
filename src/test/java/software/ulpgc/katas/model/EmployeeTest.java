package software.ulpgc.katas.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    private final Employee ana = Employee.of("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000);

    @Test
    void of_creates_employee_with_given_fields() {
        assertEquals("Ana", ana.name());
        assertEquals(LocalDate.of(1985, 3, 12), ana.birthdate());
        assertEquals(Gender.Female, ana.gender());
        assertEquals("Sales", ana.department());
        assertEquals(32000, ana.salary());
    }

    @Test
    void incrementSalary_returns_new_employee_with_increased_salary() {
        Employee incremented = ana.incrementSalary(100);
        assertEquals(32100, incremented.salary());
        assertEquals(ana.name(), incremented.name());
        assertEquals(ana.birthdate(), incremented.birthdate());
        assertEquals(ana.gender(), incremented.gender());
        assertEquals(ana.department(), incremented.department());
    }

    @Test
    void incrementSalary_does_not_modify_original() {
        ana.incrementSalary(100);
        assertEquals(32000, ana.salary());
    }
}
