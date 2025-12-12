package org.example.StreamApi.flatmapMethod;

import java.util.*;

public class PracticeQuestions {
    public static void main(String[] args) {

        // Question 1 : We have a list of sentences, and we want to extract all words from them -
        List<String> sentences = Arrays.asList("Hello world", "Java Streams are powerful", "flatMap is useful");
        List<String> list = sentences.stream()
                .map(sentence -> sentence.split(" "))
                .flatMap(Arrays::stream)
//                .flatMap(sentenceArr -> Stream.of(sentenceArr))
                .toList();
        System.out.println(list);

        // Question 2 : You have a List<List<Integer>> representing multiple lists of numbers,
        //              Convert this into a single list of integers using flatMap.
        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );

        List<Integer> list1 = numbers.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println(list1);

        // Question 3 : You have a List of lists of even numbers, stored as List<List<Integer>>.
        //              Flatten this nested structure into a single sorted List<Integer> in descending order.
        List<List<Integer>> evenNumbers = Arrays.asList(
                Arrays.asList(2, 4, 6),
                Arrays.asList(8, 10),
                Arrays.asList(12, 14, 16, 18)
        );

        List<Integer> list2 = evenNumbers.stream()
                .flatMap(List::stream)
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(list2);

        // Question 4 :  Flatten this into a list of words (splitting each sentence by spaces),
        //               filter out words with less than 4 letters before collecting to List.
        List<String> sentences2 = Arrays.asList(
                "Java is powerful",
                "Streams are awesome",
                "FlatMap is tricky but useful"
        );

        List<String> list3 = sentences2.stream().map(sentence -> sentence.split(" "))
                .flatMap(Arrays::stream)
                .filter(word -> word.length() >= 4)
                .toList();
        System.out.println(list3);

        // Question 5 : You have a List of lists of numbers (List<List<Integer>>).
        //              Flatten the structure, remove duplicates, and collect only even numbers in descending order

        List<List<Integer>> numberLists = Arrays.asList(
                Arrays.asList(10, 15, 20),
                Arrays.asList(25, 30, 35, 10),
                Arrays.asList(40, 45, 50, 30)
        );

        List<Integer> list4 = numberLists.stream()
                .flatMap(List::stream)
                .filter(num -> num % 2 == 0)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(list4);


        // Question 6 :  You have a List<Set<String>>, where each set contains different skill names.
        //               Flatten this structure and collect unique skills in sorted order.

        List<Set<String>> skills = Arrays.asList(
                Set.of("Java", "Spring", "Docker"),
                Set.of("Kubernetes", "Docker", "AWS"),
                Set.of("Java", "Microservices", "AWS")
        );

        List<String> list5 = skills.stream()
                .flatMap(Set::stream)
                .distinct()
                .sorted()
                .toList();
        System.out.println(list5);

        // Question 7 : You have a List<Optional<String>>, where some values might be empty.
        //              Flatten this structure to extract only non-empty values.

        List<Optional<String>> optionalNames = Arrays.asList(
                Optional.of("Alice"),
                Optional.empty(),
                Optional.of("Bob"),
                Optional.empty(),
                Optional.of("Charlie")
        );

        List<String> list7 = optionalNames.stream()
                .flatMap(Optional::stream)
                .toList();
        System.out.println(list7);

        // Question 8 : You have a Map<String, List<String>>, where each key represents a category,
        //              and the value is a list of items in that category.
        //              Flatten this structure into a unique sorted list of all items.

        Map<String, List<String>> categoryItems = Map.of(
                "Fruits", List.of("Apple", "Banana"),
                "Vegetables", List.of("Carrot", "Broccoli"),
                "SeasonalFruits", List.of("Mango", "Apple")
        );

        List<String> list6 = categoryItems.values().stream()
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .toList();
        System.out.println(list6);
    }
}
