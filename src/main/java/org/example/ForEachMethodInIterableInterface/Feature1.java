package org.example.ForEachMethodInIterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Feature1 {
    public static void main(String[] args) {
        // Feature 1 : forEach() method in Iterable interface

        List<Integer> intList = new ArrayList<>();
        for (int i = 1; i <= 10; i++) intList.add(i);

        System.out.println("intList = " + intList);

        // Before Java 8 : Traversing intList using iterator.
        Iterator<Integer> iterator = intList.iterator();
        while (iterator.hasNext()) {
            Integer next = iterator.next();
            System.out.println(next);
        }

        // After Java 8 : Traversing through forEach method of Iterable interface with anonymous class.
        intList.forEach(integer -> {
            System.out.println(integer);
        });
    }
}
