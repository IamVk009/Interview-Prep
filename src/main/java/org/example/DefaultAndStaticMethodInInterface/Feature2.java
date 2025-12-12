package org.example.DefaultAndStaticMethodInInterface;

public class Feature2 {
    public static void main(String[] args) {
        TestImpl test = new TestImpl();
        System.out.println(test.add(11, 22));
        System.out.println(test.subtract(11, 22));
        System.out.println(Test.multiply(11, 22));
    }
}
