package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.Comparator;

public class SecondLargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {11, 43, 223, 566, 11, 566, 23, 89, 231};
        System.out.println("Second Largest Element in Arraay = " + getSecondLargestElement(arr));
    }

    private static int getSecondLargestElement(int[] arr) {
        Integer secondLargest = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Provided Array does not contain second largest element "));

        return secondLargest;
    }
}
