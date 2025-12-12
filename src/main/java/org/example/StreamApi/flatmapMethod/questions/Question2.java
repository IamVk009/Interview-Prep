package org.example.StreamApi.flatmapMethod.questions;

import org.example.StreamApi.flatmapMethod.Department;
import org.example.StreamApi.flatmapMethod.Employee;
import org.example.StreamApi.flatmapMethod.EmployeeSummary;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Question2 {
    public static void main(String[] args) {

        /*
           You have the same List<Department> where each department contains employees :
            ✔ Flatten the list of departments into a list of employees
            ✔ Filter out employees earning less than $60,000
            ✔ Convert employee names to uppercase
            ✔ Sort the remaining employees by salary in descending order
            ✔ Collect the result into a List<EmployeeSummary>
        */

        List<Department> departments = Arrays.asList(
                new Department("IT", Arrays.asList(new Employee("Alice", 70000), new Employee("Bob", 65000))),
                new Department("HR", Arrays.asList(new Employee("Charlie", 50000), new Employee("David", 48000))),
                new Department("Finance", Arrays.asList(new Employee("Eve", 90000)))
        );

        List<EmployeeSummary> list = departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee.getSalary() >= 60000)
                .map(employee -> new EmployeeSummary(employee.getName().toUpperCase(), employee.getSalary()))
                .sorted(Comparator.comparing(EmployeeSummary::getSalary).reversed())
                .toList();
        System.out.println(list);

        // Solution 2 : Include Department Name in Employee Summary.
        List<EmployeeSummary> list1 = departments.stream()
                .flatMap(department -> department.getEmployees().stream()
                        .map(employee ->
                                new EmployeeSummary(employee.getName().toUpperCase(),
                                        employee.getSalary(),
                                        department.getDeptName())))
                .filter(employeeSummary -> employeeSummary.getSalary() >= 60000)
                .sorted(Comparator.comparing(EmployeeSummary::getSalary).reversed())
                .toList();
        System.out.println(list1);

    }
}
