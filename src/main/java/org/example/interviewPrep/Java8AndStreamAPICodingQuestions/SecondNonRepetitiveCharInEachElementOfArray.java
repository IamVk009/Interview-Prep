package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SecondNonRepetitiveCharInEachElementOfArray {
    public static void main(String[] args) {
        String [] arr = {"arrays", "apple", "rrat"}; // s, l, t
        String [] arr1 = {"arrays", "apple", "rrat", "arrays"}; // s, l, t
        Map<String, Long> frequency = getFrequency2(arr1);
        System.out.println(frequency);
//        System.out.println(getFrequencyString("I am flash"));
//        System.out.println(getSecondNonRepeatingChar(arr));
//        System.out.println(getSNRC(arr));
//        System.out.println(getSNRC2(arr));
//        System.out.println(getSNRCinStr("apple"));
        System.out.println(getSNRC6(arr));
    }

    public static Map<String, Long> getFrequency(String [] arr) {
        Map<String, Long> collect = Stream.of(arr)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return collect;
    }

    public static Map<String, Long> getFrequency2(String [] arr) {
        return Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    public static Map<Character, Long> getFrequencyString(String str) {
        Map<Character, Long> collect = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return collect;
    }

    static List<Character> getSecondNonRepeatingChar(String [] arr) {
        List<Character> list = Arrays.stream(arr)
                .map(word -> {
                    LinkedHashMap<Character, Long> freqMap = word.chars()
                            .mapToObj(c -> (char) c)
                            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                    return freqMap.entrySet().stream()
                            .filter(e -> e.getValue() == 1)
                            .skip(1)
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse(null);
                }).toList();
        return list;
    }

    static List<Character> getSNRC(String [] arr) {
        List<Character> list = Arrays.stream(arr)
                .map(word -> {
                    LinkedHashMap<Character, Long> freqMap = word.chars()
                            .mapToObj(w -> (char) w)
                            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                    return freqMap.entrySet().stream()
                            .filter(e -> e.getValue() == 1)
                            .skip(1)
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse(null);
                }).toList();
        return list;
    }

    static List<Character> getSNRC2(String[] arr) {
        List<Character> list = Arrays.stream(arr)
                .map(word -> {
                    LinkedHashMap<Character, Long> freqMap = word.chars().mapToObj(c -> (char) c)
                            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                    return freqMap.entrySet().stream()
                            .filter(e -> e.getValue() == 1)
                            .skip(1)
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse(null);
                }).toList();
        return list;
    }

    static Character getSNRCinStr(String str) {
        Character c1 = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .skip(1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        return c1;
    }

    static List<Character> getSNRC3(String [] arr) {
        List<Character> list = Arrays.stream(arr)
                .map(word -> {
                    LinkedHashMap<Character, Long> freqMap = word.chars()
                            .mapToObj(c -> (char) c)
                            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                    return freqMap.entrySet().stream()
                            .filter(e -> e.getValue() == 1)
                            .skip(1)
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse(null);
                }).toList();
        return list;
    }

    static List<Character> getSNRC4(String[] arr) {
        List<Character> list = Arrays.stream(arr).map(
                word -> {
                    LinkedHashMap<Character, Long> freqMap = word.chars()
                            .mapToObj(c -> (char) c)
                            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                    return freqMap.entrySet()
                            .stream()
                            .filter(e -> e.getValue() == 1)
                            .skip(1)
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse(null);
                }
        ).toList();
        return list;
    }

    static List<Character> getSNRC5(String [] arr) {
        List<Character> list = Arrays.stream(arr).map(
                word -> {
                    LinkedHashMap<Character, Long> freqMap = word.chars()
                            .mapToObj(c -> (char) c)
                            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

                    return freqMap.entrySet()
                            .stream()
                            .filter(e -> e.getValue() == 1)
                            .skip(1)
                            .map(Map.Entry::getKey)
                            .findFirst()
                            .orElse(null);
                }
        ).toList();
        return list;
    }

    static List<Character> getSNRC6(String [] arr) {
        List<Character> list = Arrays.stream(arr).map(word -> {
            LinkedHashMap<Character, Long> freqMap = word.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

            return freqMap.entrySet()
                    .stream()
                    .filter(e -> e.getValue() == 1)
                    .skip(1)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse(null);
        }).toList();
        return list;
    }
}