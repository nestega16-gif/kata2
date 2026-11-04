package software.ulpgc.katas.model;

import java.time.LocalDate;

public record Employee(String name, LocalDate birthdate, Gender gender, String department, long salary) {

}
