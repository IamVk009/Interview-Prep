package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

public class a1b2c3d4 {
    public static void main(String[] args) {
        String str = "abbbbccccdddddeeeeee";
        StringBuilder stringBuilder = new StringBuilder();
        int count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i-1) == str.charAt(i)) {
                count++;
            } else {
                stringBuilder.append(str.charAt(i-1));
                stringBuilder.append(count);
                count = 1;
            }
        }

        stringBuilder.append(str.charAt(str.length() - 1));
        stringBuilder.append(count);
        System.out.println(stringBuilder);
    }
}
