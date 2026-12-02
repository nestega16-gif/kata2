package software.ulpgc.katas.infraestructure.adapters.OUT;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;
import software.ulpgc.katas.architecture.ports.EmployeeWriter;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;

import java.io.*;
import java.nio.file.Path;
import java.util.List;

public class FileEmployeeWriter implements EmployeeWriter {
    private final Path file;
    public FileEmployeeWriter(Path file) {
        this.file = file;
    }

    @Override
    public void write(List<Employee> employees) {
        try(OutputStream out = new FileOutputStream(file.toFile())){
            writeFrom(employees, out);
        } catch (IOException e) {
            throw new InvalidSourceException("No se pudo acceder al fichero");
        }
    }

    private void writeFrom(List<Employee> employees, OutputStream out) throws IOException {
        try(Writer writer = new OutputStreamWriter(out)) {
            writeFrom(employees, writer);
        }
    }

    private void writeFrom(List<Employee> employees, Writer writer) throws IOException {
        writeHeader(writer);
        writeBody(employees, writer);
    }


    private static final String HEADER = "name\tbirthdate\tgender\tdepartment\tsalary";
    private void writeHeader(Writer writer) throws IOException {
        writer.write(HEADER);
    }

    private void writeBody(List<Employee> employees, Writer writer) throws IOException {
        for(String e: employees.stream().map(this::serializeTsv).toList()) writer.write(e);
    }

    private String  serializeTsv(Employee employee) {
        return String.format("\n%s\t%s\t%s\t%s\t%d",
                employee.name(),
                employee.birthdate(),
                employee.gender().getName(),
                employee.department(),
                employee.salary()
                );
    }
}
