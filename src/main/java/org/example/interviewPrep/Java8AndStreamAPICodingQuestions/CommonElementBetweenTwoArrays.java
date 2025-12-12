package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;

public class CommonElementBetweenTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 10};
        int[] arr2 = {4, 5, 6, 7, 8, 1};
        System.out.println("Common Elements in both Arrays : ");

        /*int[] commonElements = getCommonElements(arr1, arr2);
        for (int i : commonElements) {
            System.out.println(i);
        }*/

        int[] commonElements1 = getCommonElements1(arr1, arr2);
        for (int i : commonElements1) {
            System.out.println(i);
        }
    }

    // Normal Approach
/*
    private static int[] getCommonElements(int[] arr1, int[] arr2) {
        int[] commonElements = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr2[j] == arr1[i]) {
                    commonElements[i] = arr2[j];
                }
            }
        }
        return commonElements;
    }
*/

    // Java 8 Approach
    private static int[] getCommonElements1(int[] arr1, int[] arr2) {

        int[] array = Arrays.stream(arr1)
                .filter(elementFromArr1 -> Arrays.stream(arr2).anyMatch(elementFromArr2 -> elementFromArr2 == elementFromArr1))
                .toArray();

        // If you want to collect it as a list.
//        List<Integer> commonElements = Arrays.stream(arr1)
//                .filter(elementFromArr1 -> Arrays.stream(arr2).anyMatch(elementFromArr2 -> elementFromArr2 == elementFromArr1))
//                .boxed()
//                .toList();
//        System.out.println(commonElements);
        return array;
    }
}

