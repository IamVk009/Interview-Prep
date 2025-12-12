package org.example.interviewPrep.polymorphism;

public class Main {
    public static void main(String[] args) {
        Cricket cricket = new Cricket();
        cricket.overs();
        Odi odi = new Odi();
        odi.overs();
        odi.overs(10);
//        odi.overs(10.90);
        Cricket cricket1 = new Odi();
    }
}
