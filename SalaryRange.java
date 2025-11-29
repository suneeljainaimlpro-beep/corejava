package com.emp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SalaryRange {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alice", "HR", "New York", 70000, 30));
        employees.add(new Employee(2, "Bob", "Engineering", "San Francisco", 120000, 28));
        employees.add(new Employee(3, "Carol", "HR", "Chicago", 75000, 35));
        employees.add(new Employee(4, "Dave", "Engineering", "Austin", 115000, 32));
        employees.add(new Employee(5, "Eve", "Sales", "Seattle", 90000, 29));
        employees.add(new Employee(6, "Frank", "Sales", "Boston", 88000, 40));


        List<Employee> employeeList_SalaryRange=employees.stream().filter(e -> e.getSalary() >= 80000 && e.getSalary() <= 120000).toList();
        System.out.println("Employees with salary between 80000 and 120000:" +employeeList_SalaryRange);


        Map<String, Map<String, List<Employee>>> salaryBuckets =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getCity,
                                Collectors.groupingBy(e -> {
                                    if (e.getSalary() < 30000) return "LOW";
                                    if (e.getSalary() <= 60000) return "MEDIUM";
                                    return "HIGH";
                                })));
        System.out.println("Employees with salary between 80000 and 120000:" +salaryBuckets);

       // 🔟 Get names of top 3 highest-paid employees
        List<String> top3 =
                employees.stream()
                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
                        .limit(3)
                        .map(Employee::getName)
                        .toList();

        System.out.println("Employees with top3 salary :" +top3);




       // Find second highest salary
        Double secondHighest =
                employees.stream()
                        .map(Employee::getSalary)
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst()
                        .orElse(null);
        System.out.println("Second highest salary :" +secondHighest);



    }

    }
