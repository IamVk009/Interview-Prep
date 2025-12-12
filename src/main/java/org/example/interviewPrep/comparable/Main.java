package org.example.interviewPrep.comparable;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Person[] arr = {new Person("Rohit", 37),
                new Person("Virat", 35),
                new Person("Shubhaman", 26),
                new Person("Ravindra", 32),
                new Person("Yashaswi", 22)};

        for (Person person : arr) {
            System.out.println(person);
        }

        System.out.println("-------------------------------------------------------------------------");

        Arrays.sort(arr); // We are able to use this sort method directly because Person class implements
        // Comparable interface which provides compareTo method in which we can define our sorting order.

        for (Person person : arr) {
            System.out.println(person);
        }

        List<Person> people = new ArrayList<>();
        people.add(new Person("Rohit", 37));
        people.add(new Person("Virat", 35));
        people.add(new Person("Shubhaman", 26));
        people.add(new Person("Ravindra", 32));
        people.add(new Person("Yashaswi", 22));

        System.out.println("People1 List before Sorting : \n" + people);
        Collections.sort(people); // We are able to use this sort method directly because Person class implements
        // Comparable interface which provides compareTo method in which we can define our sorting order.
        System.out.println("People1 List after Sorting : \n" + people);

        List<Fruits> fruits = new ArrayList<>();
        fruits.add(new Fruits("Papaya", 55));
        fruits.add(new Fruits("Watermelon", 75));
        fruits.add(new Fruits("Guava", 15));
        fruits.add(new Fruits("Beetroot", 45));
        fruits.add(new Fruits("Carrot", 23));

        List<Fruits> list = fruits.stream().sorted().toList();
        System.out.println(list);
    }
}
