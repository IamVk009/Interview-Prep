package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class FindPrimeNumbersFromList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(22, 3, 15, 19, 24, 29, 97, 101, 111);
        System.out.println("Prime Numbers : " + getPrimeNumbers(list));
    }

    private static List<Integer> getPrimeNumbers(List<Integer> integers) {
        List<Integer> primeNumbers = integers.stream()
                .filter(integer -> {
                    int i = 2;
                    while (i <= integer / 2) {
                        if (integer % i == 0) {
                            return false;
                        }
                        i++;
                    }
                    return true;
                }).toList();
        return primeNumbers;
    }

}
