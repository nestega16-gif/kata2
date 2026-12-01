package software.ulpgc.katas;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.*;
import software.ulpgc.katas.infraestructure.adapters.FileEmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.UrlEmployeeReader;

import java.util.List;

public class Main {


    static void main() {
        EmployeeReader employeeReader1 = new FileEmployeeReader(INPUT_FILE_PATH);
        List<Employee> employees1 = employeeReader1.load();

        EmployeeReader employeeReader2 = new UrlEmployeeReader(INPUT_URL);
        List<Employee> employees2 = employeeReader2.load();

        EmployeeWriter employeeWriter1 = new  SummaryEmployeeWriter(OUTPUT_FILE_PATH_1);
        employeeWriter1.write(employees1);

        EmployeeWriter employeeWriter2 = new  SummaryEmployeeWriter(OUTPUT_FILE_PATH_2);
        employeeWriter2.write(employees2);
    }
}