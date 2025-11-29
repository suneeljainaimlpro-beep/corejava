package com.emp;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CustomCollectorJoinNames {
    public static void main(String[] args) {
        List<Employee> employees = sample();

        Collector<Employee, StringBuilder, String> customCollector = Collector.of(
                StringBuilder::new,
                (sb, e) -> {
                    if (sb.length() > 0) sb.append(",");
                    sb.append(e.getName().toUpperCase());
                },
                (sb1, sb2) -> {
                    if (sb1.length() == 0) return sb2;
                    if (sb2.length() == 0) return sb1;
                    sb1.append(",").append(sb2);
                    return sb1;
                },
                StringBuilder::toString
        );

        String result = employees.stream().collect(customCollector);
        System.out.println("Joined UPPERCASE names: " + result);
    }

    private static List<Employee> sample() {
        return Arrays.asList(
                new Employee(1, "Alice", "HR", "NY", 70000, 30),
                new Employee(2, "Bob", "Engineering", "SF", 120000, 28),
                new Employee(3, "Carol", "HR", "NY", 75000, 35)
        );
    }
}

