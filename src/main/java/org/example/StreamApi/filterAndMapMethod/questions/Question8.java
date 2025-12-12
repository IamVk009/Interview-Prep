package org.example.StreamApi.filterAndMapMethod.questions;

import java.util.Arrays;
import java.util.List;

public class Question8 {
    public static void main(String[] args) {
    /*
        Given a list of integers, write a Java program that:
            Filters numbers that are divisible by 3.
            Multiplies each of those numbers by 5.
            Collects the transformed numbers into a new list.
            Prints the final list.
    */

        List<Integer> numbers = Arrays.asList(10, 15, 20, 30, 45, 50, 60);
        List<Integer> list = numbers.stream().filter(num -> num % 3 == 0)
                .map(num -> num * 5)
                .toList();
        System.out.println(list);

    }
}
