package org.example.interviewPrep.strings.questions;

public class Question1 {
    public static void main(String[] args) {
        String str = "aabbccdddeeeeffz";
        System.out.println(reverseString1(str));
        System.out.println(reverseString2(str));
        System.out.println(reverseString3(str));
    }

    static String reverseString1(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    static String reverseString2(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i = str.length() - 1; i >= 0; i--) {
            stringBuilder.append(charArray[i]);
        }
        return stringBuilder.toString();
    }

    static String reverseString3(String str) {
        return new StringBuilder(str).reverse().toString();
    }
}
