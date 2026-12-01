package software.ulpgc.katas.model;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    private final Employee ana = new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000);

    @Test
    void constructor_creates_employee_with_given_fields() {
        assertEquals("Ana", ana.name());
        assertEquals(LocalDate.of(1985, 3, 12), ana.birthdate());
        assertEquals(Gender.Female, ana.gender());
        assertEquals("Sales", ana.department());
        assertEquals(32000, ana.salary());
    }

    @Test
    void employees_with_same_fields_are_equal() {
        Employee other = new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000);
        assertEquals(ana, other);
        assertEquals(ana.hashCode(), other.hashCode());
    }

    @Test
    void employees_with_different_salary_are_not_equal() {
        Employee other = new Employee("Ana", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32100);
        assertNotEquals(ana, other);
    }
}
