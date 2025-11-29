package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class DeptTotalToMap {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        Map<String, Double> map = employees.stream()
                .collect(Collectors.toMap(
                        Employee::getDepartment,
                        Employee::getSalary,
                        Double::sum
                ));

        System.out.println("Department -> total salary (toMap): " + map);
    }

    private static List<Employee> sample() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "NY", 70000, 30),
                new Employee(2, "Bob", "Engineering", "SF", 120000, 28),
                new Employee(3, "Carol", "HR", "NY", 75000, 35),
                new Employee(4, "Dave", "Engineering", "SF", 115000, 32)
        );
    }
}

