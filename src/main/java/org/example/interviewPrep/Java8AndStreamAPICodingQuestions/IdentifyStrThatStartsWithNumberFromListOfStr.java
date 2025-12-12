package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;

public class IdentifyStrThatStartsWithNumberFromListOfStr {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Guava", "Apple", "Banana", "99Chikoo", "Grapes", "Watermelon", "1Apple", "12Banana");
        List<String> list1 = list.stream()
                .filter(fruit -> Character.isDigit(fruit.charAt(0)))
                .toList();
        System.out.println(list1);

        String str = "ravar";

    }
}
