package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MergeTwoSortedListIntoSingleSortedList {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(11, 22, 33);
        List<Integer> list2 = Arrays.asList(44, 55, 66);

        List<Integer> list = Stream.concat(list2.stream(), list1.stream())
                .sorted()
                .toList();
        System.out.println(list);

        List<Integer> list3 = Arrays.asList(1, 22, 3, 15, 19, 24, 29, 97, 101, 111);
        List<Integer> list4 = list3.stream()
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
        System.out.println(list4);

//        list3.stream().forEach(integer -> {
//            int i = 1;
//            while (i < i/2) {
//                if (integer % i == 0) {
//                    continue;
//                }
//            }
//        });
//
//        list3.stream()
    }
}
