package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountNoOfOccurenceOfWordInStr {
    public static void main(String[] args) {
        String str = "My name is flash and flash is my name The fastest man alive";
        List<String> list2 = Arrays.asList(str.split(" "));
        Map<String, Long> collect3 = list2.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("collect3 : " + collect3);
        String[] s = str.split(" ");
        System.out.println(s[1]);
        char[] charArray = str.toCharArray();
        System.out.println(charArray[1]);

        List<String> list = Arrays.asList(str.split(" "));
        System.out.println(list);
        Map<String, Long> collect = list.stream().collect(Collectors.groupingBy(str1 -> str1, Collectors.counting()));
        System.out.println(collect);

        String sentence = "Java is a popular programming language. Java is widely used in web development, mobile apps, and enterprise software. Java has a large community and a vast ecosystem of tools.";
        List<String> list1 = Arrays.asList(sentence.split(" "));
        System.out.println(list1);
        Map<String, Long> collect1 = list1.stream().collect(Collectors.groupingBy(element -> element, Collectors.counting()));
        System.out.println(collect1);

        Map<String, Long> collect2 = list1.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect2);
    }
}