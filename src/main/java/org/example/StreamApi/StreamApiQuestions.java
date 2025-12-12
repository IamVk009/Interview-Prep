package org.example.StreamApi;

import java.util.*;
import java.util.stream.Collectors;

public class StreamApiQuestions {
    public static void main(String[] args) {
        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = integers.stream()
                .reduce(0, (a, b) -> a + b); // (a, b) -> a + b is a lambda expression for addition
        System.out.println(sum); // Prints 15

        //  Question : 1 - Find the longest word that starts with the letter 'J' and print it.
        List<String> words = Arrays.asList(
                "Java", "Jungle", "Jellyfish", "Python", "JavaScript", "Jet", "Jumpy", "Joyful", "Jaguar"
        );

        Optional<String> longestWord = words.stream()
                .filter(word -> word.startsWith("J"))
                .max((word1, word2) -> Integer.compare(word1.length(), word2.length()));

        // Print result using method reference.
        longestWord.ifPresent(System.out::println);

        // Print result without using method reference.
        longestWord.ifPresent(word -> System.out.println(word));

        // Question : 2 -  Filter the even numbers from list of integers, multiply each number by 2 and find the sum of the resulting numbers.

        // Approach : 1
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Integer result1 = numbers.stream()
                .filter(i -> i % 2 == 0)
                .map(i -> i * 2)
                .reduce(0, (a, b) -> a + b);
        System.out.println(result1);

        // Approach : 2
        Integer result2 = numbers.stream()
                .filter(i -> i % 2 == 0)
                .map(i -> i * 2).collect(Collectors.summingInt(i -> i));
        System.out.println(result2);

        // Approach : 3
        Integer result3 = numbers.stream()
                .filter(i -> i % 2 == 0)
                .map(i -> i * 2)
                .mapToInt(i -> i)
                .sum();
        System.out.println(result3);

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> list1 = list.stream().filter(num -> num % 2 != 0)
                .map(num -> num * 2)
                .toList();
        System.out.println("List 1 : " + list1);

        // Find second largest element in this array.
        int[] arr = {11, 43, 223, 566, 11, 566, 23, 89, 231};
        Integer i = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .findFirst()
                .get();
        System.out.println(i);

        // Find kth largest element in this array.
        int[] arr1 = {11, 43, 223, 566, 11, 566, 23, 89, 231};
        int k = 4;
        Integer i1 = Arrays.stream(arr1)
                .boxed()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(k - 1)
                .findFirst()
                .get();
        System.out.println(i1);

        // Use Stream API to sum only even numbers
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6);
        Integer i2 = numbers2.stream()
                .filter(num -> num % 2 == 0)
                .mapToInt(Integer::intValue)
                        .sum();
        System.out.println(i2);

        // Use Stream API to collect names with length > 4
        List<String> names = Arrays.asList("Tom", "Jerry", "Michael", "Ana", "Chris");
        List<String> list2 = names.stream()
                .filter(name -> name.length() > 4).toList();
        System.out.println(list2);

        // Use Stream API to group by string length
        List<String> names1 = Arrays.asList("Tom", "Jerry", "Michael", "Ana", "Chris");
        Map<Object, List<String>> collect = names1.stream()
                .collect(Collectors.groupingBy(name -> name.length()));
        System.out.println(collect);

        // Use Stream API to produce [1, 4, 9, 16, 25]
        List<Integer> numbers3 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list3 = numbers3.stream()
                .map(num -> num * num).toList();
        System.out.println(list3);

        // Use Stream API to find the longest name
        List<String> names2 = Arrays.asList("Tom", "Alexander", "Ana", "Christine");
        String s = names2.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null);
        System.out.println(s);



    }
}
