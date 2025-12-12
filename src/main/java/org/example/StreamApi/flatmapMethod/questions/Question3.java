package org.example.StreamApi.flatmapMethod.questions;

import org.example.StreamApi.flatmapMethod.Student;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question3 {
    public static void main(String[] args) {

//        Use flatMap to extract all unique courses across all students.
//        Sort the courses alphabetically.
//        Collect them into a List<String>.

        List<Student> students = Arrays.asList(
                new Student("Alice", Arrays.asList("Math", "Physics", "Chemistry")),
                new Student("Bob", Arrays.asList("Biology", "Math", "English")),
                new Student("Charlie", Arrays.asList("History", "Math", "Physics")),
                new Student("David", Arrays.asList("Computer Science", "Math", "English"))
        );

        List<String> list = students.stream()
                .flatMap(student -> student.getCourses().stream())
                .distinct()
                .sorted()
                .toList();
        System.out.println(list);

        //  Extract all courses across all students.
        //  Count how many students are enrolled in each course.
        //  Store the result in a Map<String, Long>, where:
        //  Key = Course Name
        //  Value = Number of students enrolled in that course

        Map<String, Long> collect = students.stream()
                .flatMap(student -> student.getCourses().stream())
                .collect(Collectors.groupingBy(course -> course, Collectors.counting()));
        System.out.println(collect);

        //  Extract all unique skills across all students.
        //  Count how many students have each skill.
        //  Store the result in a Map<String, Long>, where:
        //  Key = Skill name
        //  Value = Number of students having that skill
        //  Print the result.

        List<Student> students2 = List.of(
                new Student("Alice", List.of("Java", "Python", "SQL")),
                new Student("Bob", List.of("Python", "JavaScript", "SQL")),
                new Student("Charlie", List.of("Java", "C++", "SQL")),
                new Student("David", List.of("Java", "Python", "Go")),
                new Student("Eve", List.of("JavaScript", "Python", "C++"))
        );

        // Note : Assume course = skill in this solution
        Map<String, Long> collect1 = students2.stream()
                .flatMap(student -> student.getCourses().stream())
                .collect(Collectors.groupingBy(course -> course, Collectors.counting()));
        System.out.println(collect1);

        //  Extract all unique projects across all employees.
        //  Count how many employees are working on each project.
        //  Store the result in a Map<String, Long>, where:
        //  Key = Project name
        //  Value = Number of employees working on that project
        //  Print the result.

        // Note : Assume Student = Employee, Course = Projects.
        List<Student> employees = List.of(
                new Student("Alice", List.of("AI", "Cloud", "Security")),
                new Student("Bob", List.of("Cloud", "E-commerce", "Security")),
                new Student("Charlie", List.of("AI", "Blockchain", "Security")),
                new Student("David", List.of("AI", "Cloud", "IoT")),
                new Student("Eve", List.of("Blockchain", "E-commerce", "Cloud"))
        );

        Map<String, Long> collect2 = employees.stream()
                .flatMap(employee -> employee.getCourses().stream())
                .collect(Collectors.groupingBy(course -> course, Collectors.counting()));
        System.out.println(collect2);
    }
}
