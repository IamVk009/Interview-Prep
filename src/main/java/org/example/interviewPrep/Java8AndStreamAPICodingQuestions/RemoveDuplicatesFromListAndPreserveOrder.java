package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicatesFromListAndPreserveOrder {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Guava", "Apple", "Banana", "Chikoo", "Grapes", "Watermelon", "Apple", "Banana");
        List<String> list1 = list.stream()
                .distinct()
                .toList();
        System.out.println(list1);
    }
}
