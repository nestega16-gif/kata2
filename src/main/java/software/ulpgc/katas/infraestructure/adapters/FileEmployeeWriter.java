package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.ports.EmployeeWriter;
import software.ulpgc.katas.architecture.model.Employee;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public class FileEmployeeWriter implements EmployeeWriter {
    private final Path filePath;
    public FileEmployeeWriter(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public void write(List<Employee> employees) {
        try(OutputStream out = new FileOutputStream(filePath.toFile())) {
            write(employees, out);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static final Charset CODIFICATION = StandardCharsets.UTF_8;
    private void write(List<Employee> employees, OutputStream out) throws IOException {
        try(Writer writer = new OutputStreamWriter(out, CODIFICATION)) {
            write(writer, employees);
        }
    }

    private void write(Writer writer, List<Employee> employees) throws IOException {
        writeHeader(writer);
        writeBody(writer, employees);
    }

    private static final String HEADER = "name\tbirthdate\tgender\tdepartment\tsalary\n";
    private void writeHeader(Writer writer) throws IOException {
        writer.write(HEADER);
    }

    private void writeBody(Writer writer, List<Employee> employees) {
        employees.stream().map(this::serialize).forEach(str -> {
            try {
                writer.write(str);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private String serialize(Employee employee) {
        return String.format("%s\t%s\t%s\t%s\t%d\n",
                employee.name(), employee.birthdate(),
                employee.gender().getValue(), employee.department(),
                employee.salary());
    }

}
