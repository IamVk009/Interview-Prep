package org.example.StreamApi.filterAndMapMethod.questions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Question10 {
    public static void main(String[] args) {
        /*
            Given a list of city names (strings), write a Java program that:
                1. Filters cities with names longer than 5 characters.
                2. Converts them to lowercase.
                3. Sorts them alphabetically.
                4. Collects and prints the resulting list.
        */

        List<String> cities = Arrays.asList("Mumbai", "Delhi", "Bangalore", "Chennai", "Goa", "Pune");
        // Solution - 1 :
        List<String> list = cities.stream().filter(city -> city.length() > 5)
                .map(city -> city.toLowerCase())
                .sorted(new Comparator<String>() {
                    @Override
                    public int compare(String c1, String c2) {
                        return c1.compareTo(c2);
                    }
                }).collect(Collectors.toList());
        System.out.println(list);

        // Solution - 2 : Optimized
        List<String> list1 = cities.stream()
                .filter(city -> city.length() > 5)
                .map(String::toLowerCase)
                .sorted()
                .toList();
        System.out.println(list1);
    }
}
