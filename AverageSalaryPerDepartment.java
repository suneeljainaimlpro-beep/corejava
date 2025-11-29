package com.emp;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Improved, convention-compliant version of Average_salary_per_Department.
 * - Class name uses CamelCase
 * - Extracts sample data into a helper method
 * - Prints results in a readable format
 */
public class AverageSalaryPerDepartment {

    public static void main(String[] args) {
        List<Employee> employees = sampleEmployees();

        // 1) Department -> Average Salary
        Map<String, Double> avgSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));

        System.out.println("Department -> average salary:");
        avgSalary.forEach((dept, avg) -> System.out.printf("  %s -> %.2f\n", dept, avg));

        // 2) Highest paid employee in each department
        Map<String, Optional<Employee>> highestPaid = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        System.out.println("\nDepartment -> highest paid employee:");
        highestPaid.forEach((dept, optEmp) -> System.out.printf("  %s -> %s\n", dept, optEmp.map(Employee::getName).orElse("<none>")));

        // 3) Employees earning more than 50K, grouped by city
        Map<String, List<Employee>> employeesByCity = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.groupingBy(Employee::getCity));

        System.out.println("\nCity -> employees earning >50K:");
        employeesByCity.forEach((city, list) -> System.out.printf("  %s -> %s\n", city, names(list)));

        // 4) City -> Department -> Employees
        Map<String, Map<String, List<Employee>>> cityDepartmentMap = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity,
                        Collectors.groupingBy(Employee::getDepartment)));

        System.out.println("\nCity -> Department -> employees:");
        cityDepartmentMap.forEach((city, map) -> {
            System.out.println("  " + city + ":");
            map.forEach((dept, list) -> System.out.println("    " + dept + " -> " + names(list)));
        });

        // 5) City -> Department -> Employee count
        Map<String, Map<String, Long>> cityDepartmentCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity,
                        Collectors.groupingBy(Employee::getDepartment, Collectors.counting())));

        System.out.println("\nCity -> Department -> employee count:");
        cityDepartmentCount.forEach((city, map) -> {
            System.out.println("  " + city + ":");
            map.forEach((dept, count) -> System.out.println("    " + dept + " -> " + count));
        });

        // 6) Department -> Age Group (Young/Experienced)
        Map<String, Map<String, List<Employee>>> deptAgeGroup = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.groupingBy(e -> e.getAge() < 30 ? "Young" : "Experienced")));

        System.out.println("\nDepartment -> age groups:");
        deptAgeGroup.forEach((dept, map) -> System.out.println("  " + dept + " -> " + map));
    }

    private static List<Employee> sampleEmployees() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "New York", 70000, 30),
                new Employee(2, "Bob", "Engineering", "San Francisco", 120000, 28),
                new Employee(3, "Carol", "HR", "Chicago", 75000, 35),
                new Employee(4, "Dave", "Engineering", "Austin", 115000, 32),
                new Employee(5, "Eve", "Sales", "Seattle", 90000, 29),
                new Employee(6, "Frank", "Sales", "Boston", 88000, 40)
        );
    }

    private static String names(List<Employee> list) {
        return list.stream().map(Employee::getName).collect(Collectors.joining(", "));
    }
}
