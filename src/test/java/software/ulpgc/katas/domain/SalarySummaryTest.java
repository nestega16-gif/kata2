package software.ulpgc.katas.domain;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.domain.SalarySummary;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SalarySummaryTest {

    private static Employee employee(String department, long salary) {
        return new Employee("X", LocalDate.of(1990, 1, 1), Gender.Male, department, salary);
    }

    // ---------- Casos base ----------
    @Test
    void empty_list_produces_empty_summary() {
        assertTrue(SalarySummary.from(List.of()).averageSalaryByDepartment().isEmpty());
    }

    @Test
    void single_employee_average_is_its_salary() {
        Map<String, Double> avg = SalarySummary.from(List.of(employee("Sales", 32000)))
                .averageSalaryByDepartment();
        assertEquals(Map.of("Sales", 32000.0), avg);
    }

    // ---------- Casos límite ----------
    @Test
    void zero_salaries_average_zero() {
        Map<String, Double> avg = SalarySummary.from(List.of(employee("Sales", 0), employee("Sales", 0)))
                .averageSalaryByDepartment();
        assertEquals(0.0, avg.get("Sales"));
    }

    @Test
    void average_can_be_non_integer() {
        Map<String, Double> avg = SalarySummary.from(List.of(employee("Sales", 1), employee("Sales", 2)))
                .averageSalaryByDepartment();
        assertEquals(1.5, avg.get("Sales"), 1e-9);
    }

    @Test
    void department_names_are_case_sensitive() {
        Map<String, Double> avg = SalarySummary.from(List.of(employee("Sales", 100), employee("sales", 200)))
                .averageSalaryByDepartment();
        assertEquals(2, avg.size());
        assertEquals(100.0, avg.get("Sales"));
        assertEquals(200.0, avg.get("sales"));
    }

    @Test
    void large_salaries_are_averaged_correctly() {
        long big = 1_000_000_000_000L;
        Map<String, Double> avg = SalarySummary.from(List.of(employee("Board", big), employee("Board", big * 3)))
                .averageSalaryByDepartment();
        assertEquals(2.0 * big, avg.get("Board"), 1e-3);
    }

    // ---------- Caso general ----------
    @Test
    void averages_are_grouped_by_department() {
        List<Employee> employees = List.of(
                employee("Sales", 30000), employee("Sales", 34000),
                employee("Engineering", 50000), employee("Engineering", 54000), employee("Engineering", 58000),
                employee("Finance", 41000));
        Map<String, Double> avg = SalarySummary.from(employees).averageSalaryByDepartment();

        assertEquals(3, avg.size());
        assertEquals(32000.0, avg.get("Sales"), 1e-9);
        assertEquals(54000.0, avg.get("Engineering"), 1e-9);
        assertEquals(41000.0, avg.get("Finance"), 1e-9);
    }
}
