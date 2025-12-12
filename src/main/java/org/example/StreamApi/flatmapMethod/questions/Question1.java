package org.example.StreamApi.flatmapMethod.questions;

import org.example.StreamApi.flatmapMethod.Department;
import org.example.StreamApi.flatmapMethod.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Question1 {
    public static void main(String[] args) {
        // You have a List<Department>, where each department has a list of employees.
        // Flatten the structure to get a list of all employees from all departments.

        List<Department> departments = Arrays.asList(
                new Department("IT", Arrays.asList(new Employee("Alice", 70000), new Employee("Bob", 65000))),
                new Department("HR", Arrays.asList(new Employee("Charlie", 50000), new Employee("David", 48000))),
                new Department("Finance", Arrays.asList(new Employee("Eve", 90000)))
        );

        List<Employee> list = departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .toList();
        System.out.println(list);

        // Solution2 : Sort the list of employees based on salary in descending order.
        List<Employee> list1 = departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .toList();
        System.out.println(list1);
    }
}
