package org.example.interviewPrep.strings;

public class Test {
    public static void main(String[] args) {
        String s1 = "Zello";
        String s2 = "World";

        int compared = s1.compareTo(s2);
        System.out.println(compared);

        int compared1 = s1.compareToIgnoreCase(s2);
        System.out.println(compared1);

        String s3 = new String("World");
        System.out.println(s3);
        System.out.println(s3.equals(s2));
        System.out.println(s3 == s2);

        String intern = s3.intern();
        System.out.println(intern);
        System.out.println(intern == s2);

    }
}
