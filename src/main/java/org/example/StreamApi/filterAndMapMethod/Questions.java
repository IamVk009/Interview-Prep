package org.example.StreamApi.filterAndMapMethod;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Questions {

    public static void main(String[] args) {
        /*
            Question 1 :
            You have a list of Person objects.
            Each Person has a name, an age, and a city. Write a Java Stream operation that:
                > Filters the list to keep only the people who are over 25 years old.
                > Converts their name to uppercase.
                > Only includes people who live in "New York" or "Los Angeles."
                > Collects the results into a list of strings, where each string is the name of the person in uppercase.
        */

        List<Person> people = Arrays.asList(
                new Person("Alice", 30, "New York"),
                new Person("Bob", 22, "San Francisco"),
                new Person("Charlie", 28, "Los Angeles"),
                new Person("David", 35, "New York"),
                new Person("Eve", 24, "Chicago"),
                new Person("Frank", 40, "Los Angeles")
        );

        List<String> list = people.stream().filter(person -> person.getAge() > 25
                        && (Objects.equals(person.getCity(), "New York")
                        || Objects.equals(person.getCity(), "Los Angeles")))
                .map(person -> person.getName().toUpperCase())
                .toList();
        System.out.println("Person Name aged 25+ Living in New York or LA = \n" + list);

        List<Person> list1 = people.stream().filter(person -> person.getAge() > 25
                        && (Objects.equals(person.getCity(), "New York")
                        || Objects.equals(person.getCity(), "Los Angeles")))
                .map(person -> new Person(person.getName().toUpperCase(), person.getAge(), person.getCity()))
                .toList();
        System.out.println("Person Details aged 25+ Living in New York or LA = \n" + list1);

        /*
            Question 2 :
            you have a list of Employee objects. Each Employee has an id, name, salary, and a list of skills.
            You have to -
                > Filter out employees whose salary is greater than 50,000.
                > Map the remaining employees to a new object that only contains the employee’s name
                  and a list of their skills (only skills that are longer than 4 characters).
                > Collect these results into a list of custom EmployeeSkillsDTO objects,
                  which hold the name and a list of the filtered skills.
        */

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", 70000, Arrays.asList("Java", "SQL", "Spring", "Python")),
                new Employee(2, "Bob", 45000, Arrays.asList("Java", "JavaScript", "React", "CSS")),
                new Employee(3, "Charlie", 80000, Arrays.asList("Go", "Python", "Docker", "Kubernetes")),
                new Employee(4, "David", 40000, Arrays.asList("Java", "HTML", "CSS")),
                new Employee(5, "Eve", 55000, Arrays.asList("C++", "Java", "MongoDB"))
        );

        List<EmployeeSkillsDTO> result = employees.stream()
                .filter(employee -> employee.getSalary() >= 50000)
                .map(
                        employee -> {
                            List<String> filteredSkills =
                                    employee.getSkills().stream()
                                            .filter(skill -> skill.length() > 4).toList();

                            return new EmployeeSkillsDTO(employee.getName(), filteredSkills);
                        }
                ).toList();

        System.out.println("Result = \n" + result);

        List<EmployeeSkillsDTO> employeeSkillsDTOList = employees.stream().filter(employee -> employee.getSalary() >= 50000)
                .map(employee -> {
                    List<String> filteredSkills = employee.getSkills()
                            .stream().filter(skill -> skill.length() > 4).toList();
                    return new EmployeeSkillsDTO(employee.getName(), filteredSkills);
                }).toList();
        System.out.println(employeeSkillsDTOList);

        /*
            Question 3 :
            you have a list of Employee objects. Each Employee has an id, name, salary, and a list of skills.
            You have to -
                > Filter out employees whose salary is greater than 50,000
                  and who have at least one skill related to Java (the skill name contains the word "Java").
                > Map the remaining employees to a new EmployeeSkillsDTO object that only contains the employee’s name
                  in uppercase and a list of their skills (only those skills that have the word "Java" in them).
                > Sort the resulting list of EmployeeSkillsDTO by employee name in alphabetical order.
                > Collect these results into a list of custom EmployeeSkillsDTO objects,
                  which hold the name and a list of the filtered skills.
        */

        List<Employee> employees3 = Arrays.asList(
                new Employee(5, "Eve", 55000, Arrays.asList("C++", "Java", "MongoDB")),
                new Employee(1, "Alice", 70000, Arrays.asList("Java", "SQL", "Spring", "Python")),
                new Employee(2, "Bob", 450000, Arrays.asList("Java", "JavaScript", "React", "CSS")),
                new Employee(3, "Charlie", 80000, Arrays.asList("Go", "Python", "Docker", "Kubernetes")),
                new Employee(4, "David", 40000, Arrays.asList("Java", "HTML", "CSS")));

//        Solution 1 :

//        List<EmployeeSkillsDTO> list2 = employees3.stream()
//                .filter(employee ->
//                        employee.getSkills().stream().anyMatch(skill -> skill.contains("Java")) && employee.getSalary() >= 50000)
//                .map(employee ->
//                        new EmployeeSkillsDTO(employee.getName().toUpperCase(), employee.getSkills().stream().filter(skill -> skill.contains("Java")).toList()))
//                .sorted(new Comparator<EmployeeSkillsDTO>() {
//                    @Override
//                    public int compare(EmployeeSkillsDTO e1, EmployeeSkillsDTO e2) {
//                        return e1.getName().compareTo(e2.getName());
//                    }
//                }).toList();
//        System.out.println(list2);

//      Solution 2 : More Optimized than Solution 1.
        List<EmployeeSkillsDTO> employeeWithJavaSkillsAndSalaryGt50k = employees3.stream()
                .filter(employee ->
                        employee.getSalary() >= 50000
                                && employee.getSkills().stream().anyMatch(skill -> skill.contains("Java")))
                .map(employee -> new EmployeeSkillsDTO(employee.getName().toUpperCase(), employee.getSkills().stream().filter(skill -> skill.contains("Java")).toList()))
//                .sorted(Comparator.comparing(employeeSkillsDTO -> employeeSkillsDTO.getName()))
                .sorted(Comparator.comparing(EmployeeSkillsDTO::getName)) // Using Method Reference.
                .toList();

        System.out.println("Employee Skilled in Java and Salary Greater than 50k = \n" + employeeWithJavaSkillsAndSalaryGt50k);
    }
}























