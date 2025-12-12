package org.example.DefaultAndStaticMethodInInterface;

public interface Test {

    int subtract(int a, int b);

    default int add(int a, int b) {
        return a + b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }
}
