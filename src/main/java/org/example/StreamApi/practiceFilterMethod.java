package org.example.StreamApi;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class practiceFilterMethod {
    public static void main(String[] args) {
        // Example 1 :  Filtering Even Numbers - You have a list of integers. Filter out and keep only the even numbers.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNumbers = numbers.stream().filter(number -> number % 2 == 0).toList();
        System.out.println("Even Numbers = " + evenNumbers);

        // Example 2 : Filtering Strings with a Specific Length - You have a list of strings. Filter out and keep only the strings that are longer than 4 characters.
        List<String> words = Arrays.asList("apple", "banana", "kiwi", "mango", "pear");
        List<String> wordsWith4PlusChars = words.stream().filter(word -> word.length() > 4).toList();
        System.out.println("Words with 4+ characters : " + wordsWith4PlusChars);

        // Example 3 : You have a list of integers - Filter out negative numbers, Square the remaining positive numbers.
        List<Integer> integers = Arrays.asList(-5, 2, 3, -1, 7, 0, -4, 6);
        List<Integer> integerList = integers.stream().filter(integer -> integer >= 0)
                .map(integer -> integer * integer)
                .toList();
        System.out.println("Positive Squared Integers : " + integerList);

        // Use Stream API to convert all names to uppercase
        List<String> names = Arrays.asList("john", "jane", "doe");
        List<String> list = names.stream().map(name -> name.toUpperCase()).toList();
        System.out.println(list);
        List<String> list1 = names.stream().map(String::toUpperCase).toList();
        System.out.println(list1);

        // Use Stream API to find the first number > 10
        List<Integer> numbers1 = Arrays.asList(5, 9, 12, 3, 15);
        Integer i = numbers1.stream().filter(num -> num > 10).findFirst().get();
        System.out.println(i);

        // Use Stream API to count names starting with "A"
        List<String> names1 = Arrays.asList("Alice", "Bob", "Charlie", "David", "Amanda");
        long count1 = names1.stream()
                .filter(name -> name.startsWith("A"))
                .count();
        System.out.println(count1);

        // Use Stream API to remove duplicates
        List<Integer> numbers2 = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

    }
}
