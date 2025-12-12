package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;

public class FindAllNumbersStartingWith1 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(11, 202, 18, 33, 17, 441, 141, 55, 13);
        List<Integer> list1 = list.stream()
                .filter(num -> String.valueOf(num).startsWith("1"))
                .toList();
        System.out.println(list1);
        System.out.println(list1.get(1).getClass().getName());

        // Numbers not starting with 1
        List<Integer> list2 = list.stream()
                .filter(num -> !String.valueOf(num).startsWith("1"))
                .toList();
        System.out.println(list2);
    }
}
