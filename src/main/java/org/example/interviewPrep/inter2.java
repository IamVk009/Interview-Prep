package org.example.interviewPrep;

public interface inter2 {
    default void print() {
        System.out.println("Print inter2");
    }

    static void display() {
        System.out.println("Display 2");
    }

    void add(int a, int b);
}
