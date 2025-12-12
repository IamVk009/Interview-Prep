package org.example.interviewPrep.interfaces;

public class InterImpl implements inter1, inter2{
    // If there are two methods with same signature in two different interfaces,
    // then the class implementing both the interfaces need to provide implementation of that methods only once to satisfy both the interfaces.
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    // If there are two default methods with same signature in two different interfaces,
    // Then we can call implementation of any one of them separately like below -
    // Why we have to call any one implementation ?
    // In java, since both the implemented interfaces has this method and with same signature,
    // so jvm gets confused regarding exactly which method to call?
    // Hence, we need to call any one of the two default methods.
    @Override
    public int multiply(int a, int b) {
//        return inter1.super.multiply(a, b);
        return inter2.super.multiply(a, b);
    }

/*
    // We can also call both the default methods and write our own logic on top of it -
    @Override
    public int multiply(int a, int b) {
        int multiply1 = inter1.super.multiply(a, b);
        int multiply2 = inter2.super.multiply(a, b);
        return multiply1 * multiply2;
    }
*/

    // If there are static methods in place of default methods with similar scenario as above,
    // Then you do not need to override any method, since static methods can be called based on the interface class name.
    // You can see in Main class for example.

}
