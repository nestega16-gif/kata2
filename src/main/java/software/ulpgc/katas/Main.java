package software.ulpgc.katas;

import software.ulpgc.katas.adapters.fileEmployeeReader;
import software.ulpgc.katas.adapters.fileEmployeeWriter;
import software.ulpgc.katas.adapters.urlEmployeeReader;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.ports.EmployeeReader;
import software.ulpgc.katas.ports.EmployeeWriter;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import java.net.URI;

public class Main {
    static void main() {
        Main.run();
    }
    private static final Path EMPLOYEES_INPUT_FILE = Path.of("src", "main", "resources", "employee-in.tsv");
    private static final Path EMPLOYEES_OUPUT_FILE = Path.of("src", "main", "resources", "employee-out.tsv");
    private static final URL EMPLOYEES_URL = toUrl("https://raw.githubusercontent.com/nestega16-gif/dataContainer/refs/heads/main/employee.tsv");

    private static URL toUrl(String address) {
        try {
            return URI.create(address).toURL();
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static final long SALARY_INCREMENTATION = 100;

    private static void run() {

        EmployeeReader employeeReader = new fileEmployeeReader(EMPLOYEES_INPUT_FILE);
        List<Employee> employees = employeeReader.load();

        double averageSalary = employees.stream().mapToLong(Employee::salary).average().orElse(0);

        System.out.println(String.format("El salario medio es %.2f", averageSalary));


        EmployeeReader employeeReader2 = new urlEmployeeReader(EMPLOYEES_URL);
        List<Employee> employees2 = employeeReader2.load();

        List<Employee> employees2transformed = employees2.stream()
                .map(e->e.incrementSalary(SALARY_INCREMENTATION)).toList();
        EmployeeWriter employeeWriter = new fileEmployeeWriter(EMPLOYEES_OUPUT_FILE);
        employeeWriter.write(employees2transformed);

    }





}
