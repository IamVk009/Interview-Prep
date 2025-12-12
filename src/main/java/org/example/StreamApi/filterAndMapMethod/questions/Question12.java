package org.example.StreamApi.filterAndMapMethod.questions;

import org.example.StreamApi.filterAndMapMethod.Department;
import org.example.StreamApi.filterAndMapMethod.Employee;
import org.example.StreamApi.filterAndMapMethod.EmployeeSummary;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question12 {
    public static void main(String[] args) {
        /*
            You have a list of Employee objects. Each Employee has: id (Integer), name (String), age (Integer), salary (Double), Department (an object containing deptName and location).
            > Filter employees who fulfills both the conditions:
                1. Salary is greater than or equal to 65,000
                2. Department of the employee is not HR.
            > Map the filtered employees into a list of EmployeeSummary objects containing:
                1. name (converted to uppercase)
                2. departmentName
                3. ageCategory ("Young" if age < 30, "Experienced" otherwise)
                4. salaryAfterBonus -> Add a 10% bonus to their salary and store it in this field.
            > Sort the list of EmployeeSummary objects -
                1. First, by ageCategory (Young employees first).
                2. Then, by salaryAfterBonus in descending order.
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

        List<EmployeeSummary> list = employees.stream()
                .filter(employee -> (employee.getSalary() >= 65000 && !employee.getDepartment().getDeptName().equals("HR")))
                .map(employee -> new EmployeeSummary(employee.getName().toUpperCase(),
                        employee.getDepartment().getDeptName(),
                        ((employee.getAge() > 30) ? "Experienced" : "Young"),
                        (employee.getSalary() + employee.getSalary() * 0.1)))
                .sorted((emp1, emp2) -> emp2.getAgeCategory().compareTo(emp1.getAgeCategory()))
                .sorted((emp1, emp2) -> Double.compare(emp2.getSalaryAfterBonus(), emp1.getSalaryAfterBonus()))
                .collect(Collectors.toList());

        System.out.println(list);
    }
}
