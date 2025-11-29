package com.emp;

import java.util.ArrayList;
import java.util.List;

public class Sumsalary {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alice", "HR", "New York", 70000, 30));
        employees.add(new Employee(1, "Alice", "HR", "New York", 70000, 30));
        employees.add(new Employee(2, "Bob", "Engineering", "San Francisco", 120000, 28));
        employees.add(new Employee(3, "Carol", "HR", "Chicago", 75000, 35));
        employees.add(new Employee(4, "Dave", "Engineering", "Austin", 115000, 32));
        employees.add(new Employee(5, "Eve", "Sales", "Seattle", 90000, 29));
        employees.add(new Employee(6, "Frank", "Sales", "Boston", 88000, 40));

        Double salarySum = employees.stream().filter(e -> e.getAge() > 30)
                .mapToDouble(Employee::getSalary).sum();
        System.out.println("Sum of salaries of employees older than 30: " + salarySum);

    }
}
