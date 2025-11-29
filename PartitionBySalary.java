package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class PartitionBySalary {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        Map<Boolean, List<Employee>> res = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getSalary() > 50000));

        System.out.println("Partitioned (salary>50k) keys: " + res.keySet());
        System.out.println("Employees with salary >50k: " + res.get(true));
        System.out.println("Employees with salary <=50k: " + res.get(false));
    }

    private static List<Employee> sample() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "New York", 70000, 30),
                new Employee(2, "Bob", "Engineering", "San Francisco", 48000, 28),
                new Employee(3, "Carol", "HR", "Chicago", 75000, 35),
                new Employee(4, "Dave", "Engineering", "Austin", 45000, 32)
        );
    }
}
