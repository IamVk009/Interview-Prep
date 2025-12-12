package org.example.StreamApi.filterAndMapMethod.questions;

import org.example.StreamApi.filterAndMapMethod.Student;

import java.util.Arrays;
import java.util.List;

public class Question9 {
    public static void main(String[] args) {
    /*
         You are given a class Student with attributes name (String) and marks (Integer). Write a Java program that:
            1. Filters students who have scored above 75 marks.
            2. Maps the filtered students to a list of their names only.
            3. Prints the final list of names.
    */

        List<Student> students = Arrays.asList(
                new Student("Alice", 85),
                new Student("Bob", 60),
                new Student("Charlie", 78),
                new Student("David", 45),
                new Student("Eve", 90)
        );

        List<String> list = students.stream().filter(student -> student.getMarks() > 75)
//                .map(Student -> Student.getName())
                .map(Student::getName)
                .toList();
        System.out.println(list);
    }
}
