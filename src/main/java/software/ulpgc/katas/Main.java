package software.ulpgc.katas;

import software.ulpgc.katas.architecture.model.Employee;

import java.nio.file.Path;
import java.util.List;

public class Main {
    static void main() {
        Main.run();
    }


    private static Path EMPLOYEE_FILE = Path.of("src", "main", "resources", "employee-in.tsv");
    private static Path SUMMARY_FILE = Path.of("src", "main", "resources", "sumary.txt");
    static void run(){
        EmployeeLoader employeeLoader = new FileEmployeeLoader(EMPLOYEE_FILE);
        List<Employee> employeeList1 =  employeeLoader.load();

        long averageSalary = Employee.getAverageSalary(employeeList1);
        SumaryWriter sumaryWriter = new AverageSumaryWriter();
        sumaryWriter.write(averageSalary);

        EmployeeLoader employeeLoader2 =  new URLFileEmployeeLoader(EMPLOYEE_FILE);
    }


}
