package org.example.interviewPrep.Java8AndStreamAPICodingQuestions.Attempt2;

import org.example.interviewPrep.Java8AndStreamAPICodingQuestions.Attempt2.model.Employee;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ComplexProblem1 {
    public static void main(String[] args) {

//  Problem 1 : You are given a list of Employee objects.
//     Your task is to use the Stream API to:
//     Filter out employees who are:
//     Older than 25
//     Have a salary less than 60,000
//     From the filtered employees, extract only their names.
//     Return the list of names sorted alphabetically.

        List<Employee> employees = List.of(
                new Employee("Alice", 30, 55000),
                new Employee("Bob", 22, 70000),
                new Employee("Charlie", 28, 59000),
                new Employee("Diana", 26, 62000),
                new Employee("Eve", 35, 58000)
        );

//      System.out.println(employees);
        List<String> list = employees.stream()
                .filter(employee -> employee.getAge() > 25 && employee.getSalary() < 60000)
                .map(employee -> employee.getName())
                .sorted()
                .toList();
        System.out.println(list);

//  Problem 2 : You're given a list of Employee objects.
//     Using the Stream API, perform the following steps:
//     Filter employees with salary greater than or equal to 50,000.
//     Map each remaining employee to their name (i.e., extract only the name).
//     Group the names by their department.
//     Return the result as a Map<String, List<String>>, where:
//     Key = Department Name
//     Value = List of employee names in that department (who passed the salary filter)

        List<Employee> employees1 = List.of(
                new Employee("Alice", "HR", 30, 48000),
                new Employee("Bob", "Engineering", 28, 75000),
                new Employee("Charlie", "Engineering", 35, 55000),
                new Employee("Diana", "HR", 40, 52000),
                new Employee("Eve", "Marketing", 25, 50000)
        );

        Map<String, List<String>> collect = employees1.stream()
                .filter(employee -> employee.getSalary() >= 50000)
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(Employee::getName, Collectors.toList())
                        )
                );
        System.out.println(collect);

        Map<String, List<Employee>> collect1 = employees1.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(collect1);
    }
}
