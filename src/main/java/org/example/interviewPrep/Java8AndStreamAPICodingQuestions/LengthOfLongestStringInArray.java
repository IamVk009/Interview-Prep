package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;

public class LengthOfLongestStringInArray {
    public static void main(String[] args) {
        String[] fruits = {"Apple", "Banana", "Cherry", "Date", "Mango", "Watermelon", "Grapes"};
        System.out.println("Maximum length of FruitName = " + getMaximumLength(fruits));

        int[] array = Arrays.stream(fruits)
                .mapToInt(String::length)
                .toArray();
        System.out.println(Arrays.toString(array));
    }

    private static int getMaximumLength(String[] arr) {
//        int maximunLemgth = Arrays.stream(arr)
//                .mapToInt(element -> element.length())
//                .max()
//                .orElse(0);

        // Using Method Referencing
        int maximunLemgth = Arrays.stream(arr)
                .mapToInt(String::length)
                .max()
                .orElse(0);
        return maximunLemgth;
    }
}
