package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class nthHighestSalaryOfEmployee {
    public static void main(String[] args) {
        Map<String, Integer> employee = new HashMap<>();

        employee.put("Alice", 75000);
        employee.put("Bob", 82000);
        employee.put("Charlie", 67000);
        employee.put("David", 92000);
        employee.put("Eva", 88000);
        employee.put("Frank", 61000);
        employee.put("Grace", 77000);
        employee.put("Hannah", 99000);
        employee.put("Ian", 73000);
        employee.put("Julia", 86000);

        int n = 4; // Find employee with the second highest salary.

        // Let's learn how to sort the map based on the key.
        List<Map.Entry<String, Integer>> sortedMapBasedOnKeys = employee.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())) // No need to pass comparator if you want to sort in ascending order.
                .toList();
        System.out.println("Sorted Map based on Keys = " + sortedMapBasedOnKeys);

        // Let's learn how to sort the map based on value.
        List<Map.Entry<String, Integer>> sortedMapBasedOnValues = employee.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .toList();
        System.out.println("Sorted Map based on Values = " + sortedMapBasedOnValues);

        Map.Entry<String, Integer> stringIntegerEntry = employee.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .distinct()
                .toList()
                .get(n-1);
        System.out.println(stringIntegerEntry);
    }
}
