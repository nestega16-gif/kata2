package software.ulpgc.katas.infraestructure.adapters.OUT;

import software.ulpgc.katas.architecture.domain.SalarySummary;
import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeWriter;
import software.ulpgc.katas.infraestructure.adapters.InvalidSourceException;

import java.io.*;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class SummaryEmployeeWriter implements EmployeeWriter {
    private final Path file;

    public SummaryEmployeeWriter(Path file) {
        this.file = file;
    }

    @Override
    public void write(List<Employee> employees) {
        try(OutputStream out = new FileOutputStream(file.toFile())) {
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
        String summary = parse(employees);
        System.out.println(summary);
        writer.write(summary);

    }

    private String parse(List<Employee> employees) {
        return parse(SalarySummary.from(employees));
    }

    private String parse(SalarySummary salarySummary) {
        return salarySummary.averageSalaryByDepartment().entrySet()
                .stream().map(this::parse)
                .collect(Collectors.joining());
    }

    private String parse(Entry<String, Double> salaryOfDeparment){
        return String.format("Salario medio del departemento de %s: %.2f\n",
                salaryOfDeparment.getKey().toUpperCase(),
                salaryOfDeparment.getValue());
    }
}
