package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

public class MultiplicationUsingFunctionalInterface {
    public static void main(String[] args) {
        FunInter inter = (a, b) -> a*b;
        System.out.println(inter.multiply(12, 12));
    }
}
