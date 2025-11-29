package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class DeptTopEarner {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        Map<String, String> topEmp = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                opt -> opt.map(Employee::getName).orElse("<none>")
                        )));

        System.out.println("Top earner per department (name): " + topEmp);
    }

    private static List<Employee> sample() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "NY", 70000, 30),
                new Employee(2, "Bob", "Engineering", "SF", 120000, 28),
                new Employee(3, "Carol", "HR", "CHI", 75000, 35),
                new Employee(4, "Dave", "Engineering", "AUS", 115000, 32)
        );
    }
}

