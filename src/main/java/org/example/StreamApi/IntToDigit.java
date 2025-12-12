package org.example.StreamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntToDigit {
    public static void main(String[] args) {
        int x = 8972667;
        System.out.println(convertIntToDigits(x).reversed());
        List<Integer> list = Arrays.asList(89, 897, 453, 23);
        System.out.println(convertIntToDigitsOfList(list));
    }

    static List<Integer> convertIntToDigits(int integer) {
        List<Integer> integerList = new ArrayList<>();
        while (integer > 0) {
            int value = integer % 10;
            integerList.add(value);
            integer /= 10;
        }
        return integerList;
    }

    static List<Integer> convertIntToDigitsOfList(List<Integer> list) {
        int size = list.size();
        List<Integer> list1 = new ArrayList<>();
        while (size > 0) {
            for (int i = 0; i < size; i++) {
                int data = list.get(i);
                while (data > 0) {
                    int mod = list.get(i) % 10;
                    list1.add(mod);
                    data /= 10;
                }
            }
            size--;
        }
        return list1;
    }
}
