package org.example.interviewPrep.strings;

public class StringBufferVsStringBuilderVsStringUtils {
    public static void main(String[] args) {
        StringBuffer stringBuffer = new StringBuffer();
        System.out.println("Capacity of String Buffer = " + stringBuffer.capacity());

        StringBuilder stringBuilder = new StringBuilder();
        System.out.println("Capacity of StringBuilder = " + stringBuilder.capacity());

        String str = "Hello World!";

    }
}
