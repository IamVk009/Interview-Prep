package org.example.StreamApi.filterAndMapMethod.questions;

import java.util.Arrays;
import java.util.List;

public class Question7 {
    public static void main(String[] args) {
    /*
        Write a Java program that takes a list of strings and filters only those strings that are palindromes
        (i.e., they read the same forward and backward). Use Java's Stream API filter method to accomplish this.
        Print the resulting list of palindromic strings.
    */

        List<String> words = Arrays.asList("madam", "apple", "racecar", "hello", "level", "world");
//        List<String> list = words.stream().filter(word -> word.equals(new StringBuilder(word).reverse().toString())).toList();
        List<String> list = words.stream().filter(Question7::isPallindrome).toList();
        System.out.println(list);

    }

    private static boolean isPallindrome(String word) {
        return word.equals(new StringBuilder(word).reverse().toString());
    }
}
