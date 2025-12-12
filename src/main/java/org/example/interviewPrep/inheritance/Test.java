package org.example.interviewPrep.inheritance;

public class Test {
    public static void main(String[] args) {
        // We can call both parent as well as child using child reference
        Mercedes mercedes = new Mercedes();
        Car car = new Mercedes();
        car.speed();
        new Object();
//        Mercedes mercedes2 = new Car();


        // We cannot call methods present in child class from Parent class reference
        Car car1 = new Car();
        car1.speed();
//        car1.milage(); // Child class method.

        // We can call both child as well as parent class methods using child class reference.
        Mercedes mercedes1 = new Mercedes();
        mercedes1.speed(); // Parent class Method.
        mercedes1.milage(); // Child Class Method.
    }
}
