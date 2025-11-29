package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class CityNamesSortedBySalary {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        Map<String, List<String>> grouped = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
                                        .map(Employee::getName)
                                        .collect(Collectors.toList())
                        )));

        System.out.println("City -> names sorted by salary desc: " + grouped);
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

