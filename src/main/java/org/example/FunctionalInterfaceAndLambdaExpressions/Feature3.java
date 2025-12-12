package org.example.FunctionalInterfaceAndLambdaExpressions;

public class Feature3 {
    public static void main(String[] args) {
        Calculator f1 = (a) -> {
            int fact = 1;
            for (int i = 1; i <= a; i++) {
                fact *= i;
            }
            return fact;
        };
        System.out.println("Factorial = " + f1.factorial(5));
    }
}
