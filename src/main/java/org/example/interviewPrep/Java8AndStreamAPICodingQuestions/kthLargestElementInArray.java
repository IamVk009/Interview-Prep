package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.Comparator;

public class kthLargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {90, 322, 32, 12, 53, 89, 38, 322, 89};
        int k = 3;

        System.out.println(k + "th Largest in Array = " + getKthLargestElementInArr(arr, k));
    }

    private static int getKthLargestElementInArr(int[] arr, int k) {
        Integer KthLargestElement = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(k - 1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Please provide valid array"));

        return KthLargestElement;
    }
}
