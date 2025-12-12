package org.example.interviewPrep.interfaces;

public interface inter1 {
    int add(int a, int b);

    default int multiply(int a, int b) {
        return a * b;
    }

    static int div(int a, int b) {
        return a / b;
    }
}
