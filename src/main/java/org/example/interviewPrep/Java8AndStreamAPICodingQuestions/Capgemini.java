package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Capgemini {
    public static void main(String[] args) {
        int[] array1 = {1, 3, 5};
        int[] array2 = {2, 4, 6};

        String[] array = IntStream.concat(IntStream.of(array1), IntStream.of(array2))
                .mapToObj(String::valueOf)
                .toArray(String[]::new);
        for (String i : array) {
            System.out.println(i);
        }

        int[] array3 = IntStream.concat(IntStream.of(array1), IntStream.of(array2))
                .toArray();
        System.out.println("-----------------");
        Arrays.sort(array3);
        for (int i : array3) {
            System.out.println(i);
        }

        System.out.println(array3[array3.length/2]);

        // Anagrams or not
        String str1 = "listen";
        String str2 = "silent";

        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        boolean equals = Arrays.equals(arr1, arr2);
        System.out.println(equals);
    }
}
