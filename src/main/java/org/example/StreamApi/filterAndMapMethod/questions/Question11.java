package org.example.StreamApi.filterAndMapMethod.questions;

import org.example.StreamApi.filterAndMapMethod.Department;
import org.example.StreamApi.filterAndMapMethod.Employee;
import org.example.StreamApi.filterAndMapMethod.EmployeeSummary;

import java.util.Arrays;
import java.util.List;

public class Question11 {
    public static void main(String[] args) {
        /*
            You have a list of Employee objects. Each Employee has: id (Integer), name (String), age (Integer), salary (Double), Department (an object containing deptName and location).
            > Filter employees where:
                1. Salary is greater than or equal to 60,000
                2. Employee name starts with "A" or "M"
            > Map the filtered employees into a list of EmployeeSummary objects containing:
                1. name (converted to uppercase)
                2. departmentName
                3. ageCategory ("Young" if age < 30, "Experienced" otherwise)
            > Sort the list of EmployeeSummary objects by salary in descending order.
            > Collect the result into a List<EmployeeSummary> and print it.
        */

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", 28, 70000.0, new Department("IT", "New York")),
                new Employee(2, "Michael", 35, 80000.0, new Department("Finance", "Chicago")),
                new Employee(3, "John", 40, 55000.0, new Department("HR", "Los Angeles")),
                new Employee(4, "Megan", 25, 62000.0, new Department("Marketing", "San Francisco")),
                new Employee(5, "Andrew", 32, 75000.0, new Department("IT", "Seattle")),
                new Employee(6, "Emma", 30, 50000.0, new Department("Finance", "Boston")),
                new Employee(7, "Mark", 45, 90000.0, new Department("Engineering", "Austin")),
                new Employee(8, "Sophia", 29, 65000.0, new Department("HR", "Denver"))
        );

        List<EmployeeSummary> list = employees.stream().filter(employee -> employee.getSalary() >= 60000
                        && (employee.getName().startsWith("A") || employee.getName().startsWith("M")))
                .map(employee -> new EmployeeSummary(employee.getName().toUpperCase(),
                        employee.getDepartment().getDeptName(),
                        (employee.getAge() < 30) ? "Young" : "Experienced",
                        employee.getSalary()))
                .sorted((emp1, emp2) -> Double.compare(emp2.getSalary(), emp1.getSalary()))
                .toList();
        System.out.println(list);
    }
}
