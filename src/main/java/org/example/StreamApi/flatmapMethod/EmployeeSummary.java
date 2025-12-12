package org.example.StreamApi.flatmapMethod;

public class EmployeeSummary {
    private String name;
    private double salary;
    private String deptName;

    public EmployeeSummary(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public EmployeeSummary(String name, double salary, String deptName) {
        this.name = name;
        this.salary = salary;
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " ($" + salary + ", " + deptName + ")";
    }
}
