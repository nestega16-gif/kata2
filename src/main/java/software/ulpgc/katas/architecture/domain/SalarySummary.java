package software.ulpgc.katas.architecture.domain;

import software.ulpgc.katas.architecture.model.Employee;

import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.averagingLong;
import static java.util.stream.Collectors.groupingBy;

public record SalarySummary(Map<String,Double> averageSalaryByDepartment) {
    public static SalarySummary from(List<Employee> employees) {
        return new SalarySummary(employees.stream()
                        .collect(groupingBy(Employee::department, averagingLong(Employee::salary))));
    }

}
