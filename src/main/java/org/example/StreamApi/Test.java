package org.example.StreamApi;

public class Test {
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        Thread thread = new Thread();
        System.out.println(thread instanceof Runnable);

        byte b = 10;
        short s = b;
        System.out.println(s);

        int a = 10;
        short x = (short) a;
        System.out.println(x);

        System.out.println(args[0]);
        Object o = Class.forName(args[0]);
        System.out.println("Class Name : " + o.getClass().getName());
    }
}
