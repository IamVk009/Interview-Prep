package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class JoinTwoStreams {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(11, 22, 33);
        List<Integer> list2 = Arrays.asList(44, 55, 66);

        Stream<Integer> concatTwoStreams = Stream
                .concat(list1.stream(), list2.stream());
        concatTwoStreams.forEach(System.out::println);
    }
}
