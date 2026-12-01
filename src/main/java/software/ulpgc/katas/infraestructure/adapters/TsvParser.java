package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.model.Employee;
import software.ulpgc.katas.architecture.model.Gender;

import java.time.LocalDate;

public class TsvParser {
    public static Employee parse(String line) {
        return parseFrom(line.split("\t"));
    }

    private static Employee parseFrom(String[] l) {
        return new Employee(l[0], LocalDate.parse(l[1]), Gender.of(l[2]), l[3], Long.parseLong(l[4]));
    }
}
