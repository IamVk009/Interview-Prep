package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateElementsInGivenIntList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 28, 27, 87, 23, 10, 20, 76, 80, 10, 10, 28);

        // Using a Set to keep track of seen elements
        Set<Integer> set = new HashSet<>();
        // If add() returns false, it means the element was already added
        Set<Integer> collect = list.stream().filter(integer -> !set.add(integer))
                .collect(Collectors.toSet()); // Collect duplicates into a set
        System.out.println(collect);

        // Question 2 : Demonstrate limit and skip intermediate operations in Stream API
        list.stream().limit(7).forEach(System.out::println); // Limits the total elements to be displayed
        System.out.println("=========================");
        list.stream().skip(7).forEach(System.out::println); // Skip first n elements


        List<Integer> list4 = Arrays.asList(10, 28, 27, 87, 23, 10, 20, 76, 80, 10, 10, 28);
        Set<Integer> integers1 = new HashSet<>();
        Set<Integer> collect2 = list4.stream().filter(element -> !integers1.add(element))
                .collect(Collectors.toSet());
        System.out.println("Collect2 = " + collect2);


        List<Integer> list2 = Arrays.asList(10, 28, 27, 87, 23, 10, 20, 76, 80, 10, 10, 28, 87);
        Set<Integer> integers = new HashSet<>();

        Set<Integer> collect1 = list2.stream().filter(integer -> !integers.add(integer))
                .collect(Collectors.toSet());
        System.out.println("Collect = " + collect1);
    }
}
