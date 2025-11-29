package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class DeptWithMaxTotalSalary {
    public static void main(String[] args) {
        List<Employee> employees = sample();
        String dept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("<none>");

        System.out.println("Department with maximum total salary: " + dept);
    }

    private static List<Employee> sample() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "NY", 70000, 30),
                new Employee(2, "Bob", "Engineering", "SF", 120000, 28),
                new Employee(3, "Carol", "HR", "CHI", 75000, 35),
                new Employee(4, "Dave", "Engineering", "AUS", 115000, 32),
                new Employee(5, "Eve", "Sales", "SEA", 90000, 29)
        );
    }
}

