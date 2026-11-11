package software.ulpgc.katas.adapters;

import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.ports.EmployeeWriter;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class fileEmployeeWriter implements EmployeeWriter {
    private final Path path;

    public fileEmployeeWriter(Path path) {
        this.path = path;
    }

    @Override
    public void write(List<Employee> employees) {
        try(OutputStream outputStream = Files.newOutputStream(path)) {
            write(outputStream, employees);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void write(OutputStream out, List<Employee> employees) throws IOException {
        write(new OutputStreamWriter(out), employees);
    }

    private static String HEADER = "name\tbirthdate\tgender\tdepartment\tsalary";

    private void write(Writer writer, List<Employee> employees) throws IOException {
        writer.write(HEADER);
        try {
            employees.stream()
                    .map(this::serialize)
                    .forEach(line->writeLine(writer, line));
        } catch (UncheckedIOException e) {
            throw  e.getCause();
        }

    }

    private String serialize(Employee employee) {
        return String.format("%s/t%s/t%s/t%s/t%d",
                employee.name(),
                employee.birthdate(),
                employee.gender().getValue(),
                employee.department(),
                employee.salary()
                );
    }

    private void writeLine(Writer writer, String line) {
        try {
            writer.write(line);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }


}
