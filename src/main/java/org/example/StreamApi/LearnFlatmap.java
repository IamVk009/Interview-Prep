package org.example.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LearnFlatmap {
    public static void main(String[] args) {
        List<List<Integer>> listOfListOfIntegers = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );

        // Question - 1 : Flatten this list using flatmap operation of StreamAPI
        List<Integer> flattenedList = listOfListOfIntegers.stream()
                .flatMap(List::stream)
                .toList();

        System.out.println(flattenedList);

        // Question - 2 : Split each sentence into words, remove any duplicates & Collect the unique words into a list.
        List<String> sentences = Arrays.asList(
                "Java is awesome",
                "Java Streams are powerful",
                "flatMap is awesome"
        );

        List<String[]> list = sentences.stream()
                .map(sentence -> sentence.split(" "))
                .toList();

        int[] arr = {11,22,334,44};
        List<int[]> list1 = Arrays.asList(arr);
        System.out.println(list1);

        String sentence = "I am Flash I am";
        System.out.println(sentence.split(" "));
        Set<String> collect = Arrays.stream(sentence.split(" ")).collect(Collectors.toSet());
        System.out.println(collect);

        List<Integer> numbers = Arrays.asList(23, 45, 67);
        int x = 27;


    }
}
