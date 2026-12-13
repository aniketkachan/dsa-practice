package com.capco.javastream;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupEmployeesbyDepartment {

    /*
        Using the same Employee record and employee dataset, group employees by their department using the Java Stream API.
        output - IT      -> [John, Bob, Sam]
HR      -> [Alice, Emma]
Finance -> [David]
     */
    public Map<String, List<Employee>> groupByDepartment(
            List<Employee> employees) {

        return employees.stream().collect(Collectors.groupingBy( a -> a.department()));
    }

    /*
    Using the same Employee record, find the highest-paid employee in each department using the Java Stream API.
     */
    public Map<String, Optional<Employee>> highestPaidByDepartment(
            List<Employee> employees) {

        return employees.stream().collect(Collectors.groupingBy(
                a -> a.department(),
                Collectors.maxBy( (a , b) -> Double.compare(a.salary(), b.salary())
                )
        ));
    }

}
record Employee(
        int id,
        String name,
        String department,
        double salary
) {}



