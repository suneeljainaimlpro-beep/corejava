package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class HighestPerCityToMap {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        Map<String, Employee> map = employees.stream()
                .collect(Collectors.toMap(
                        Employee::getCity,
                        e -> e,
                        (e1, e2) -> e1.getSalary() > e2.getSalary() ? e1 : e2
                ));

        System.out.println("Highest salary employee per city: " + map);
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

