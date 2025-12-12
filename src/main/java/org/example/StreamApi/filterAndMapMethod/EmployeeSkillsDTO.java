package org.example.StreamApi.filterAndMapMethod;

import java.util.List;

public class EmployeeSkillsDTO {
    private String name;
    private List<String> skills;

    public EmployeeSkillsDTO(String name, List<String> skills) {
        this.name = name;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public List<String> getSkills() {
        return skills;
    }

    @Override
    public String toString() {
        return "EmployeeSkillsDTO{" +
                "name='" + name + '\'' +
                ", skills=" + skills +
                '}';
    }

    // Optional: add toString() for easy printing
}
