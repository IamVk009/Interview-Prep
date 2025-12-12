package org.example.StreamApi.filterAndMapMethod.questions;

import org.example.StreamApi.filterAndMapMethod.Employee;
import org.example.StreamApi.filterAndMapMethod.EmployeeSkillsDTO;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Question4 {
    public static void main(String[] args) {
        /*
            Question 4 :
            you have a list of Employee objects. Each Employee has an id, name, salary, and a list of skills.
            You have to -
                > Filter out employees whose salary is greater than 60,000
                  and who have at least one skill related to Python (the skill name contains the word "Python").
                > Map the remaining employees to a new EmployeeSkillsDTO object that only contains the employee’s name
                  in lowercase and a list of their skills (only those skills that have the word "Python" in them).
                > Sort the resulting list of EmployeeSkillsDTO by employee name in reverse alphabetical order.
                > Collect these results into a list of custom EmployeeSkillsDTO objects,
                  which hold the name and a list of the filtered skills.
        */

        List<Employee> employees4 = Arrays.asList(
                new Employee(1, "Alice", 75000, Arrays.asList("Java", "Python", "SQL", "React")),
                new Employee(2, "Bob", 50000, Arrays.asList("Java", "JavaScript", "CSS")),
                new Employee(3, "Charlie", 90000, Arrays.asList("Python", "Django", "Flask")),
                new Employee(4, "David", 55000, Arrays.asList("C++", "Python", "SQL")),
                new Employee(5, "Eve", 65000, Arrays.asList("Java", "Python", "MongoDB"))
        );

        List<EmployeeSkillsDTO> employeeSkillsDTOList = employees4.stream()
                .filter(employee ->
                        employee.getSalary() >= 60000 && employee.getSkills().stream().anyMatch(skill -> skill.contains("Python")))
                .map(employee ->
                        new EmployeeSkillsDTO(employee.getName().toLowerCase(),
                                employee.getSkills().stream()
                                        .filter(skill -> skill.contains("Python")).toList()))
                .sorted(Comparator.comparing(EmployeeSkillsDTO::getName).reversed()).toList();

        System.out.println("Employee skilled in Python and Earning greater than 60k Per Month = \n" + employeeSkillsDTOList);
    }
}
