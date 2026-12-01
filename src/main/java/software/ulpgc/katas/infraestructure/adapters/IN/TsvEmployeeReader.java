package software.ulpgc.katas.infraestructure.adapters.IN;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;
import software.ulpgc.katas.architecture.ports.EmployeeReader;
import software.ulpgc.katas.infraestructure.adapters.InvalidEmployeeException;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class TsvEmployeeReader implements EmployeeReader {
    private final InputStream inputStream;

    public TsvEmployeeReader(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    @Override
    public List<Employee> load() {
        return loadFrom(new LineNumberReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)));
    }

    private List<Employee> loadFrom(LineNumberReader reader) {
        return reader.lines()
                .skip(1)
                .filter(line -> !line.isBlank())
                .map(line -> parse(line, reader.getLineNumber()))
                .flatMap(Optional::stream).toList();
    }

    private static final Logger LOGGER = Logger.getLogger(TsvEmployeeReader.class.getName());
    private Optional<Employee> parse(String line, int numberOfLine) {
        try{
            return Optional.of(TsvParser.parse(line));
        } catch(InvalidEmployeeException e){
            LOGGER.warning("Línea " + numberOfLine + " ignorada: " + e.getMessage());
            return Optional.empty();
        }
    }


    public static class TsvParser {
        private static final int FIELDS = 5;

        public static Employee parse(String line) {
            String[] l= line.split("\t", -1);
            if(l.length != FIELDS)
                throw new InvalidEmployeeException("Se pasaron " + l.length + " campos cuando deben ser " + FIELDS);
            return parseFrom(l);
        }

        private static Employee parseFrom(String[] fields) {
            return new Employee(fields[0], parseDate(fields[1]), Gender.of(fields[2]),
                    fields[3], parseSalary(fields[4]));
        }

        private static LocalDate parseDate(String value) {
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException e) {
                throw new InvalidEmployeeException("fecha inválida: '" + value + "'", e);
            }
        }

        private static long parseSalary(String value) {
            try {
                return Long.parseLong(value);
            } catch (NumberFormatException e) {
                throw new InvalidEmployeeException("salario inválido: '" + value + "'", e);
            }
        }
    }
}
