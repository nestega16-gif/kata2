package software.ulpgc.katas;

import software.ulpgc.katas.adapters.fileEmployeeReader;
import software.ulpgc.katas.adapters.fileEmployeeWriter;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.ports.EmployeeReader;
import software.ulpgc.katas.ports.EmployeeWriter;

import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main() {
        Main.run();
    }
    private static final Path EMPLOYEES_FILE = Path.of("data", "employees.tsv");
    private static final long SALARY_INCREMENTATION = 100;

    private static void run() {

        EmployeeReader employeeReader = new fileEmployeeReader(EMPLOYEES_FILE);
        List<Employee> employees = employeeReader.load();

        double averageSalary = employees.stream().mapToLong(Employee::salary).average().orElse(0);

        System.out.println(String.format("El salario medio es %d", averageSalary));

        Employee employeeReader2 = new urlEmployeeReader();
        List<Employee> employees2 = employeeReader2.load();

        List<Employee> employees2transformed = employees2.stream()
                .map(e->e.incrementSalary(SALARY_INCREMENTATION)).toList();
        EmployeeWriter employeeWriter = new fileEmployeeWriter();
        employeeWriter.write(employees2transformed);

    }





}
