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
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void write(OutputStream out, List<Employee> employees) throws IOException {
        try(Writer w = new OutputStreamWriter(out)) {
            write(w, employees);
        }
    }

    private static final String HEADER = "name\tbirthdate\tgender\tdepartment\tsalary\n";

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
        return String.format("%s\t%s\t%s\t%s\t%d\n",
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
