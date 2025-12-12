package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;

public class SecondSmallestElementInArray {
    public static void main(String[] args) {
        int[] arr = {11, 43, 223, 566, 11, 566, 23, 89, 231};
        int[] arr1 = {11, 11, 11, 11}; // This will throw error.
        int[] arr2 = {11, 12, 11, 11};
        int[] arr3 = {}; // This will throw error.
        System.out.println("Second Smallest Element in Arr : " + getSecondSmallestElement(arr));
        System.out.println("Second Smallest Element in Arr : " + getSecondSmallestElement(arr2));
//        System.out.println("Second Smallest Element in Arr : " + getSecondSmallestElement(arr3));
    }

    private static int getSecondSmallestElement(int[] arr) {
        int secondSmallest = Arrays.stream(arr)
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Array does not contain second smallest element"));

        return secondSmallest;
    }
}
