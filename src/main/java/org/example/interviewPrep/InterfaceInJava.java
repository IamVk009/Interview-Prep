package org.example.interviewPrep;

public class InterfaceInJava implements inter1, inter2{

    public void print1() {
        inter1.super.print();
    }

    public void print2() {
        inter2.super.print();
    }

    public void display1() {
        inter1.display();
    }

    public void display2() {
        inter2.display();
    }

    @Override
    public void print() {
//        inter1.super.print();
    }

    @Override
    public void add(int a, int b) {

    }

    @Override
    public void add() {
        System.out.println(100);
    }
}
