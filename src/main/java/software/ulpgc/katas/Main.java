package software.ulpgc.katas;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.*;
import software.ulpgc.katas.infraestructure.adapters.IN.*;
import software.ulpgc.katas.infraestructure.adapters.OUT.*;

import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class Main {


    private static final Path INPUT_FILE_PATH = Path.of("kata2","src","main","resources","employee-in.tsv");
    private static final Path OUTPUT_FILE_PATH_1 = Path.of("kata2","src","main","resources","employee-sumary.txt");
    private static final Path OUTPUT_FILE_PATH_2 = Path.of("kata2","src","main","resources","employee-.toutsv");
    private static final URL INPUT_URL = URI.create("");

    static void main() {
        EmployeeReader employeeReader1 = new FileEmployeeReader(INPUT_FILE_PATH);
        List<Employee> employees1 = employeeReader1.load();

        EmployeeReader employeeReader2 = new UrlEmployeeReader(INPUT_URL);
        List<Employee> employees2 = employeeReader2.load();

        EmployeeWriter employeeWriter1 = new SummaryEmployeeWriter(OUTPUT_FILE_PATH_1);
        employeeWriter1.write(employees1);

        EmployeeWriter employeeWriter2 = new  FileEmployeeWriter(OUTPUT_FILE_PATH_2);
        employeeWriter2.write(employees2);
    }
}