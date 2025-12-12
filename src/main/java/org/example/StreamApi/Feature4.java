package org.example.StreamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Feature4 {
    public static void main(String[] args) {

        List<Integer> myList = new ArrayList<>();
        for (int i = 0; i < 10; i++) myList.add(i);
        System.out.println(myList);
        System.out.println("------------------------------------------------------------");

        // Sequential Stream
        Stream<Integer> sequentialStream = myList.stream();

        sequentialStream.forEach(integer -> {
            int fact = 1;
            for (int i = 1; i <= integer; i++) {
                fact *= i;
            }
            System.out.println(fact);
        });
        System.out.println("------------------------------------------------------------");

        // Parallel Stream
        Stream<Integer> parallelledStream = myList.parallelStream();

        Stream<Integer> integersDivisibleBy2 = parallelledStream.filter(integer -> integer % 2 == 0);
        integersDivisibleBy2.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<Integer> myList2 = new ArrayList<>();
        for (int i = 11; i < 20; i++) myList2.add(i);
        System.out.println(myList2);
        System.out.println("------------------------------------------------------------");

        // Iterate over myList2 and find sum of all elements greater than 15.
        int sum = myList2.stream().filter(i -> i > 15).mapToInt(i -> i).sum();
        System.out.println(sum);

        int add = myList2.stream().filter(i -> i > 15).reduce(0, (a, b) -> a + b);
        System.out.println(add);
    }
}
