package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.ports.EmployeeLoader;
import software.ulpgc.katas.architecture.ports.EmployeeSerializer;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class InputStreamEmployeeLoader  implements EmployeeLoader {
    private final InputStream inputStream;
    private static final Charset CODIFICATION = StandardCharsets.UTF_8;
    private final EmployeeSerializer serializer;

    public InputStreamEmployeeLoader(InputStream inputStream, EmployeeSerializer serializer) {
        this.inputStream = inputStream;
        this.serializer = serializer;
    }

    @Override
    public List<Employee> load() {
        try(Reader reader = new InputStreamReader(inputStream, CODIFICATION)) {
            return load(reader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private List<Employee> load(Reader reader) throws IOException {
        return reader.readAllLines()
                .stream().skip(1).map(s -> serializer.serialize(s)).toList();
    }

}
