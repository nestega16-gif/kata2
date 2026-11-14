package software.ulpgc.katas;

import software.ulpgc.katas.architecture.model.Employee;

import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main() {
        Main.run();
    }


    private static Path EMPLOYEE_IN_FILE = Path.of("src", "main", "resources", "employee-in.tsv");
    private static Path SUMMARY_FILE = Path.of("src", "main", "resources", "sumary.txt");
    private static final URL EMPLOYEES_URL = toUrl("https://raw.githubusercontent.com/nestega16-gif/dataContainer/refs/heads/main/employee.tsv");
    private static final long SALARY_INCREMENTATION = 666;
    private static Path EMPLOYEE_OUT_FILE = Path.of("src", "main", "resources", "employee-out.tsv");

    static void run(){
        EmployeeLoader employeeLoader = new FileEmployeeLoader(EMPLOYEE_IN_FILE);
        List<Employee> employeeList1 =  employeeLoader.load();

        long averageSalary = Employee.getAverageSalary(employeeList1);
        SumaryWriter sumaryWriter = new AverageSumaryWriter();
        sumaryWriter.write(averageSalary);

        EmployeeLoader employeeLoader2 =  new URLFileEmployeeLoader(EMPLOYEES_URL);
        List<Employee> employeeList2 = employeeLoader2.load();

        List<Employee> employeesWithRaise = Employee.incrementSalary(employeeList2, SALARY_INCREMENTATION);
        EmployeeWriter employeeWriter = new FileEmployeeWriter(EMPLOYEE_OUT_FILE);
        employeeWriter.write(employeesWithRaise);
    }


}
