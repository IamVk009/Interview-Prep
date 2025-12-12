package org.example.StreamApi.mapMethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class practiceMapMethod {
    public static void main(String[] args) {
        // Example 1 :  Let’s say we have a list of Person objects,
        // and we want to map each Person to their name (we’ll only keep the names from the Person objects).
        List<Person> people = Arrays.asList(
                new Person("Alice", 30),
                new Person("Bob", 25),
                new Person("Charlie", 35),
                new Person("David", 22));

//        List<String> names = people.stream().map(person -> person.getName()).toList();
        List<String> names = people.stream().map(Person::getName).toList();
        System.out.println("Person Names : " + names);

        // Example 2 : Let’s say you have a list of Person objects, Filter out people above the age of 30.
        // Map the people with age < 30 to their names and print them
        List<String> personBelow30 = people.stream().filter(person -> person.getAge() < 30)
//                .map(person -> person.getName())
                .map(Person::getName)
                .toList();
        System.out.println("Person with Age < 30 : " + personBelow30);

        // Example 3 : Map Teacher class object to TeacherDto class object.
        List<Teacher> teachers = new ArrayList<>();
        teachers.add(new Teacher(1, "Ugale", 12000.0));
        teachers.add(new Teacher(2, "Chikate", 18000.0));
        teachers.add(new Teacher(3, "Gavhane", 22000.0));
        teachers.add(new Teacher(4, "Vanjare", 42000.0));
        teachers.add(new Teacher(5, "Pawar", 32000.0));

        List<TeacherDto> teacherDtoList = teachers
                .stream()
                .map(teacher ->
                        new TeacherDto(teacher.getId(),
                                teacher.getName(),
                                teacher.getSalary()))
                .toList();

        System.out.println("Teacher DTO List : \n" + teacherDtoList);
    }
}
