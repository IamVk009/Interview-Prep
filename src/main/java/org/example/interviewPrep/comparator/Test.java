package org.example.interviewPrep.comparator;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Nuts> nutsList = new ArrayList<>();
        nutsList.add(new Nuts("Figs", 1200));
        nutsList.add(new Nuts("Cachews", 1000));
        nutsList.add(new Nuts("Pistachios", 1100));
        nutsList.add(new Nuts("Almonds", 900));

        System.out.println("NutsList Before Sorting = \n" + nutsList);

        nutsList.sort((n1, n2) -> Integer.compare(n1.getPrice(), n2.getPrice()));
        System.out.println("NutsList After Sorting based on Price of Nuts \n" + nutsList);
        nutsList.sort((n1, n2) -> n1.getName().compareTo(n2.getName()));
        System.out.println("NutsList After Sorting based on Names of Nuts \n" + nutsList);
        List<String> list = nutsList.stream().map(nuts -> nuts.getName()).toList();
        System.out.println(list);
    }
}
