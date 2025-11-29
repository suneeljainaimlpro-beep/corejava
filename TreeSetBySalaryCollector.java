package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class TreeSetBySalaryCollector {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        TreeSet<Employee> sorted = employees.stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(Employee::getSalary))));

        System.out.println("Employees in TreeSet sorted by salary (ascending):");
        sorted.forEach(System.out::println);
    }

    private static List<Employee> sample() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "NY", 70000, 30),
                new Employee(2, "Bob", "Engineering", "SF", 120000, 28),
                new Employee(3, "Carol", "HR", "NY", 75000, 35)
        );
    }
}

