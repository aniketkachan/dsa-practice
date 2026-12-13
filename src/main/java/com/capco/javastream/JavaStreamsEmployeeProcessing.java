package com.capco.javastream;

import java.util.List;
import java.util.Optional;

public class JavaStreamsEmployeeProcessing {


    /*
    Using the Java Stream API, find the second-highest distinct salary across all employees.
    If fewer than two distinct salaries exist, return an empty Optional.

    Key takeaway: For nth-highest distinct value questions, remember:
    map → distinct → sorted → skip → findFirst
     */
    public Optional<Double> findSecondHighestSalary(
            List<Employee> employees) {

        return employees.stream().map(a -> a.salary()).
                distinct().
                sorted((a, b) -> {
                    return Double.compare(b, a);
                }).skip(1).findFirst();

    }

    public record Employee(
            int id,
            String name,
            String department,
            double salary
    ) {}
}
