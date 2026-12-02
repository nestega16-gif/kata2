package software.ulpgc.katas.adapters.in;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;
import software.ulpgc.katas.infraestructure.adapters.IN.TsvEmployeeReader.TsvParser;
import software.ulpgc.katas.infraestructure.adapters.InvalidEmployeeException;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TsvParserTest {

    // ---------- Caso base ----------
    @Test
    void parses_valid_line() {
        Employee e = TsvParser.parse("Ana García López\t1985-03-12\tFemale\tSales\t32000");
        assertEquals(new Employee("Ana García López", LocalDate.of(1985, 3, 12), Gender.Female, "Sales", 32000), e);
    }

    // ---------- Casos límite: número de campos ----------
    @Test
    void empty_line_is_rejected() {
        assertThrows(InvalidEmployeeException.class, () -> TsvParser.parse(""));
    }

    @Test
    void four_fields_are_rejected() {
        InvalidEmployeeException ex = assertThrows(InvalidEmployeeException.class,
                () -> TsvParser.parse("Ana\t1985-03-12\tFemale\tSales"));
        assertTrue(ex.getMessage().contains("4"));
    }

    @Test
    void six_fields_are_rejected() {
        assertThrows(InvalidEmployeeException.class,
                () -> TsvParser.parse("Ana\t1985-03-12\tFemale\tSales\t32000\textra"));
    }

    @Test
    void trailing_tab_counts_as_extra_field() {
        assertThrows(InvalidEmployeeException.class,
                () -> TsvParser.parse("Ana\t1985-03-12\tFemale\tSales\t32000\t"));
    }

    @Test
    void space_separated_line_is_rejected() {
        assertThrows(InvalidEmployeeException.class,
                () -> TsvParser.parse("Ana 1985-03-12 Female Sales 32000"));
    }

    // ---------- Casos límite: fecha ----------
    @Test
    void leap_day_on_leap_year_is_valid() {
        assertEquals(LocalDate.of(2000, 2, 29),
                TsvParser.parse("Ana\t2000-02-29\tFemale\tSales\t1").birthdate());
    }

    @ParameterizedTest
    @ValueSource(strings = {"2001-02-29", "1985-13-01", "1985-00-10", "1985-04-31", "12/03/1985", "1985-3-12", ""})
    void invalid_dates_are_rejected(String date) {
        InvalidEmployeeException ex = assertThrows(InvalidEmployeeException.class,
                () -> TsvParser.parse("Ana\t" + date + "\tFemale\tSales\t32000"));
        assertTrue(ex.getMessage().contains("fecha"));
    }

    // ---------- Casos límite: salario ----------
    @Test
    void zero_salary_is_valid() {
        assertEquals(0, TsvParser.parse("Ana\t1985-03-12\tFemale\tSales\t0").salary());
    }

    @Test
    void max_long_salary_is_valid() {
        assertEquals(Long.MAX_VALUE,
                TsvParser.parse("Ana\t1985-03-12\tFemale\tSales\t" + Long.MAX_VALUE).salary());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "abc", "32000.50", "32,000", " 32000", "9223372036854775808"})
    void invalid_salaries_are_rejected(String salary) {
        InvalidEmployeeException ex = assertThrows(InvalidEmployeeException.class,
                () -> TsvParser.parse("Ana\t1985-03-12\tFemale\tSales\t" + salary));
        assertTrue(ex.getMessage().contains("salario"));
    }

    // ---------- Casos límite: género ----------
    @Test
    void empty_gender_is_Unknown() {
        assertEquals(Gender.Unknown, TsvParser.parse("Ana\t1985-03-12\t\tSales\t32000").gender());
    }

    @Test
    void unrecognised_gender_is_Unknown() {
        assertEquals(Gender.Unknown, TsvParser.parse("Ana\t1985-03-12\tother\tSales\t32000").gender());
    }

    // ---------- Caso general ----------
    @Test
    void parses_male_employee_from_other_department() {
        Employee e = TsvParser.parse("Carlos Martínez Ruiz\t1979-07-25\tMale\tEngineering\t54000");
        assertEquals("Carlos Martínez Ruiz", e.name());
        assertEquals(LocalDate.of(1979, 7, 25), e.birthdate());
        assertEquals(Gender.Male, e.gender());
        assertEquals("Engineering", e.department());
        assertEquals(54000, e.salary());
    }
}
