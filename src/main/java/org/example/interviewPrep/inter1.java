package org.example.interviewPrep;

public interface inter1 {

    int a = 10;

    default void print() {
        System.out.println("Print inter1");
    }

    static void display() {
        System.out.println("Display 1");
    }

    void add();
}
