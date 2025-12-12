package org.example.interviewPrep.Java8AndStreamAPICodingQuestions;

public class CommonQuestions {
    public static void main(String[] args) {
        // 1. Swapping two numbers
        int a = 10;
        int b = 20;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println(a);
        System.out.println(b);

        // 2. Reverse a number
        int num = 189234;
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }
        System.out.println(rev);

        // 3. Reverse a string
        String str = "Hello World";
        String string = new StringBuilder(str).reverse().toString();
        System.out.println(string);

        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        System.out.println(reversed);

        // 4. Count number of digits in number
        int d = 98743;
        int count = 0;
        while (d > 0) {
            d /= 10;
            count++;
        }
        System.out.println(count);

        // 5. Number is prime or not
        int num1 = 29;
        int flag = 0;
        for (int i = 2; i <= num1/2; i++) {
            if (num1 % i == 0){
                System.out.println("Not Prime");
                flag = 1;
                break;
            }
        }
        if (flag == 0) {
            System.out.println("Prime Number");
        }

        // 6. Find Missing Element from an array.
        int arr [] = {1,2,4,5};
        int sum1 = 0;
        for (int i : arr) {
            sum1 += i;
        }
        System.out.println(sum1);

        int first = arr[0];
        int last = arr[arr.length - 1];
        int sum2 = 0;
        for (int i = first; i <= last; i++) {
            sum2 += i;
        }
        System.out.println(sum2);
        System.out.println("Missing Number = " + (sum2 - sum1));

    }
}
