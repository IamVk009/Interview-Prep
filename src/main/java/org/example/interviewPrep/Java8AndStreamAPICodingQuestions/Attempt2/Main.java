package org.example.interviewPrep.Java8AndStreamAPICodingQuestions.Attempt2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


// 1. Count Frequecny of each Words in a String.
// 2. Count Frequency of each Character in a String.
// 3. Count Frequency of each integer in an array.
// 4. Count Frequency of each Character in an array.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        String dialogue = "I am gonna make him an offer he cannot refuse, I am also going to give him one gift";
        // Count frequency of each word.
        Map<String, Long> frequencyOfWord = Arrays.stream(dialogue.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyOfWord);

        // Count frequency of each alphabet.
        Map<String, Long> frequencyOfAlphabet = Arrays.stream(dialogue.replaceAll(" ", "").split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyOfAlphabet);

        List<String> words = Arrays.asList(
                "apple",
                "banana",
                "apple",    // repeated
                "orange",
                "banana",   // repeated
                "grape",
                "mango",
                "apple",    // repeated
                "kiwi",
                "orange"    // repeated
        );

        Map<String, Long> collect = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

        int[] arr = {11, 22, 33, 11, 22, 33, 44, 55, 66, 33};
        Map<Integer, Long> collect1 = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect1);

        List<Integer> list = Arrays.stream(arr).boxed().filter(element -> element % 2 == 0).toList();
        System.out.println(list);

//      1. Count frequency of elements of char array.

        char[] charArr = {'c', 'a', 'c', 'a', 'b'};
        String str = new String(charArr);
        System.out.println(str);
        Map<String, Long> collect2 = Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect2);

//        2. Convert Character Array to String -> String str = new String(charArray);
//        3. Convert String to Character Array -> str.toCharArray();
//        4. Count Frequency of Objects in Array using Stream API.

        int[] numbers = {5, 14, 12, 3, 20, 8, 15, 30, 7};
        List<Integer> list1 = Arrays.stream(numbers).boxed().filter(number -> number > 10 && number % 2 == 0).toList();
        List<Integer> list2 = Arrays.stream(numbers).boxed().filter(number -> number > 10 && number % 2 == 0)
                .sorted(Comparator.reverseOrder()).toList();
        System.out.println(list1);
        System.out.println(list2);
    }
}