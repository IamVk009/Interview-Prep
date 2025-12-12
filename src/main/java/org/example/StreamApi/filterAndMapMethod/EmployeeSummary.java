package org.example.StreamApi.filterAndMapMethod;

public class EmployeeSummary {
    private String name;
    private String deptName;
    private String ageCategory;
    private double salary;
    private double salaryAfterBonus;

    public EmployeeSummary(String name, String deptName, String ageCategory, double salary, double salaryAfterBonus) {
        this.name = name;
        this.deptName = deptName;
        this.ageCategory = ageCategory;
        this.salary = salary;
        this.salaryAfterBonus = salaryAfterBonus;
    }

    public EmployeeSummary(String name, String deptName, String ageCategory, double salaryAfterBonus) {
        this.name = name;
        this.deptName = deptName;
        this.ageCategory = ageCategory;
        this.salaryAfterBonus = salaryAfterBonus;
    }

    public String getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(String ageCategory) {
        this.ageCategory = ageCategory;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalaryAfterBonus() {
        return salaryAfterBonus;
    }

    public void setSalaryAfterBonus(double salaryAfterBonus) {
        this.salaryAfterBonus = salaryAfterBonus;
    }

    @Override
    public String toString() {
        return "EmployeeSummary{" +
                "name='" + name + '\'' +
                ", deptName='" + deptName + '\'' +
                ", ageCategory='" + ageCategory + '\'' +
                ", salary=" + salary +
                ", salaryAfterBonus=" + salaryAfterBonus +
                '}';
    }
}
