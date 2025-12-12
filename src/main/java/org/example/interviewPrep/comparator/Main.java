package org.example.interviewPrep.comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Fruits> fruitsList = new ArrayList<>();
        fruitsList.add(new Fruits("Banana", 46));
        fruitsList.add(new Fruits("Grapes", 109));
        fruitsList.add(new Fruits("Papaya", 70));
        fruitsList.add(new Fruits("Apple", 23));

        System.out.println("Fruits before Sorting : \n" + fruitsList);
        // Sorting using Custom Comparator with Lambda Function
        fruitsList.sort((f1, f2) -> Integer.compare(f1.getPrice(), f2.getPrice()));
        System.out.println("Fruits after Sorting : \n" + fruitsList);

/*
        // Sorting using Custom Comparator without Lambda Function
        System.out.println("Fruits before Sorting : \n" + fruitsList);
        fruitsList.sort(new Comparator<Fruits>() {
            @Override
            public int compare(Fruits f1, Fruits f2) {
                return Integer.compare(f1.getPrice(), f2.getPrice());
            }
        });

        System.out.println("Fruits after Sorting : \n" + fruitsList);
*/

    }
}
