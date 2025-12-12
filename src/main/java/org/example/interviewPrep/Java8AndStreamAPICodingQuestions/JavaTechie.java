package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JavaTechie {
    public static void main(String[] args) {
        // 1. Count of each character in a string
        String str = "iamflashandjavailoveyou";
        String[] split = str.split("");
        System.out.println(Arrays.toString(split));

        Map<String, Long> collect =
                Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

        List<String> list1 = Arrays.asList(split);
        Map<String, Long> collect1 = list1.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect1);

        // 2. Find Duplicate characters from String.
        String str1 = "iamflashandjavailoveyou";
        List<String> list = Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(key -> key.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("Duplicate Elements = " + list);

        // 3. Find Unique elements from given string str1
        List<String> uniqueElements = Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(key -> key.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Unique Elements = " + uniqueElements);

        // 4. Find First Non Repeating Element in a string
        LinkedHashMap<String, Long> collect2 = Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        String key1 = Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(key -> key.getValue() == 1)
                .findFirst()
                .get()
                .getKey();
        System.out.println(key1);

        // 5. Find First Repeating Element in a string
        String key2 = Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(key -> key.getValue() > 1)
                .findFirst()
                .get()
                .getKey();
        System.out.println(key2);

        // 6. Second Highest Number is an Array
        int[] numbers = {5, 9, 11, 2, 8, 21, 2};
//        Arrays.sort(numbers);
        // Sorting in ascending order
        List<Integer> list2 = Arrays.stream(numbers).boxed().sorted().toList();
        System.out.println(list2);
        // Lets sort in descending order
        List<Integer> list3 = Arrays.stream(numbers)
                .boxed()
                .sorted((i1, i2) -> Integer.compare(i2, i1))
                .toList();
        System.out.println(list3);
        System.out.println(list3.get(1));

        // One more way to sort in reverse order
        Integer first = Arrays.stream(numbers)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(first);

        // 7. Find Longest string from given array
        String[] fruits = {"Apple", "Watermelon", "Cherry", "Mango", "Orange"};
        String s = Arrays.stream(fruits)
                .reduce((w1, w2) -> (w1.length() > w2.length()) ? w1 : w2)
                .get();
        System.out.println(s);

        // 8. Find all elements in an array that starts with 1.


    }
}
