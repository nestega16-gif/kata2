package software.ulpgc.katas.architecture.model;

import java.time.LocalDate;

public record Employee(String name, LocalDate birthdate, Gender gender, String department, long salary) {

}
