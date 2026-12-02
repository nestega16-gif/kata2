package software.ulpgc.katas;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.*;
import software.ulpgc.katas.infraestructure.adapters.IN.*;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;
import software.ulpgc.katas.infraestructure.adapters.OUT.*;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class Main {


    private static final Path INPUT_FILE_PATH = Path.of("src","main","resources","employee-in.tsv");
    private static final Path OUTPUT_FILE_PATH_1 = Path.of("src","main","resources","employee-sumary.txt");
    private static final Path OUTPUT_FILE_PATH_2 = Path.of("src","main","resources","employee-out.tsv");
    private static URL INPUT_URL;

    static void main() {
        try {
            EmployeeReader employeeReader1 = new FileEmployeeReader(INPUT_FILE_PATH);
            List<Employee> employees1 = employeeReader1.load();

            EmployeeWriter employeeWriter1 = new SummaryEmployeeWriter(OUTPUT_FILE_PATH_1);
            employeeWriter1.write(employees1);
        } catch (InvalidSourceException e) {
            System.out.println(e.getMessage());
        }


        try {
            INPUT_URL = URI.create("https://raw.githubusercontent.com/nestega16-gif/dataContainer/refs/heads/main/employee.tsv").toURL();
            EmployeeReader employeeReader2 = new UrlEmployeeReader(INPUT_URL);
            List<Employee> employees2 = employeeReader2.load();

            EmployeeWriter employeeWriter2 = new  FileEmployeeWriter(OUTPUT_FILE_PATH_2);
            employeeWriter2.write(employees2);
        } catch (MalformedURLException e) {
            System.out.println("URL INVÁLIDA");
        } catch (InvalidSourceException e) {
            System.out.println(e.getMessage());
        }

    }
}