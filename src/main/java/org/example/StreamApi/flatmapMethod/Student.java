package org.example.StreamApi.flatmapMethod;

import java.util.List;

public class Student {

    private String studentName;
    private List<String> courses;

    public Student(String studentName, List<String> courses) {
        this.studentName = studentName;
        this.courses = courses;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", coursee=" + courses +
                '}';
    }
}
