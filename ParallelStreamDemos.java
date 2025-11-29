package com.emp;

import java.util.*;
import java.util.stream.Collectors;

public class ParallelStreamDemos {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5);

        List<Integer> result = list.parallelStream()
                .map(i -> {
                    System.out.println("map thread: " + Thread.currentThread().getName());
                    return i * 2;
                })
                .collect(Collectors.toList());

        System.out.println("Parallel map result (order may vary): " + result);

        int sum = list.parallelStream().reduce(0, Integer::sum);
        System.out.println("Parallel sum using Integer::sum: " + sum);

        System.out.print("forEach (parallel): ");
        list.parallelStream().forEach(i -> System.out.print(i + " "));
        System.out.println();
        System.out.print("forEachOrdered (parallel): ");
        list.parallelStream().forEachOrdered(i -> System.out.print(i + " "));
        System.out.println();
    }
}

