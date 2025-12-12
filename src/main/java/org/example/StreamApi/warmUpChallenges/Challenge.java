package org.example.StreamApi.warmUpChallenges;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class Challenge {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("alice", "bob", "alex", "michael", "sam", "amanda");
        List<String> a = names.stream().filter(name -> name.startsWith("a"))
                .map(String::toUpperCase)
                .sorted()
                .toList();
        System.out.println(a);

        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );

        List<Integer> list1 = numbers.stream().flatMap(List::stream)
                .filter(number -> number % 2 == 0)
                .sorted((num1, num2) -> Integer.compare(num2, num1))
                .toList();
        System.out.println(list1);

        List<Set<String>> skills = Arrays.asList(
                Set.of("Java", "Spring"),
                Set.of("Java", "Docker"),
                Set.of("Python", "AWS")
        );

        List<String> list = skills.stream().flatMap(Set::stream)
                .distinct()
                .toList();
        System.out.println(list);

        List<String> sentences = Arrays.asList(
                "java spring boot",
                "spring cloud aws",
                "java docker kubernetes"
        );

//        sentences.stream().flatMap(String::split)
    }

}
